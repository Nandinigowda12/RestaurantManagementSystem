
package com.restaurant.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.restaurant.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public static class CartItem {
        int food_id;
        int quantity;
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        String address = request.getParameter("address");
        String cartData = request.getParameter("cartData");

        if (name == null || mobile == null ||
            address == null || cartData == null ||
            cartData.trim().isEmpty()) {
            response.sendError(400, "Missing order details");
            return;
        }

        try {
            List<CartItem> cart = new Gson().fromJson(
                cartData,
                new TypeToken<List<CartItem>>() {}.getType()
            );

            if (cart == null || cart.isEmpty()) {
                response.sendError(400, "Cart is empty");
                return;
            }

            try (Connection con = DBConnection.getConnection()) {

                con.setAutoCommit(false);

                try {
                    BigDecimal total = BigDecimal.ZERO;

                    String priceSql =
                        "SELECT price FROM food_items WHERE food_id = ?";

                    // Calculate total using database prices
                    try (PreparedStatement ps =
                             con.prepareStatement(priceSql)) {

                        for (CartItem item : cart) {

                            if (item.food_id <= 0 ||
                                item.quantity <= 0) {
                                throw new Exception(
                                    "Invalid food item or quantity");
                            }

                            ps.setInt(1, item.food_id);

                            try (ResultSet rs = ps.executeQuery()) {

                                if (!rs.next()) {
                                    throw new Exception(
                                        "Food item not found");
                                }

                                BigDecimal price =
                                    rs.getBigDecimal("price");

                                total = total.add(
                                    price.multiply(
                                        BigDecimal.valueOf(item.quantity)
                                    )
                                );
                            }
                        }
                    }

                    // Insert order
                    String orderSql =
                        "INSERT INTO orders "
                        + "(user_id, total_amount, order_status, "
                        + "customer_name, mobile, delivery_address) "
                        + "VALUES (?, ?, 'PENDING', ?, ?, ?)";

                    int orderId;

                    try (PreparedStatement ps =
                        con.prepareStatement(
                            orderSql, Statement.RETURN_GENERATED_KEYS)) {

                        ps.setInt(1, userId);
                        ps.setBigDecimal(2, total);
                        ps.setString(3, name);
                        ps.setString(4, mobile);
                        ps.setString(5, address);

                        ps.executeUpdate();

                        try (ResultSet rs = ps.getGeneratedKeys()) {

                            if (!rs.next()) {
                                throw new Exception(
                                    "Order ID not generated");
                            }

                            orderId = rs.getInt(1);
                        }
                    }

                    // Insert order items
                    String itemSql =
                        "INSERT INTO order_items "
                        + "(order_id, food_id, quantity, price) "
                        + "VALUES (?, ?, ?, ?)";

                    try (PreparedStatement itemPs =
                             con.prepareStatement(itemSql);
                         PreparedStatement pricePs =
                             con.prepareStatement(priceSql)) {

                        for (CartItem item : cart) {

                            pricePs.setInt(1, item.food_id);

                            try (ResultSet rs =
                                     pricePs.executeQuery()) {

                                if (!rs.next()) {
                                    throw new Exception(
                                        "Food item not found");
                                }

                                BigDecimal price =
                                    rs.getBigDecimal("price");

                                itemPs.setInt(1, orderId);
                                itemPs.setInt(2, item.food_id);
                                itemPs.setInt(3, item.quantity);
                                itemPs.setBigDecimal(4, price);

                                itemPs.executeUpdate();
                            }
                        }
                    }

                    con.commit();

                    response.sendRedirect(
                        request.getContextPath()
                        + "/orderSuccess.jsp?orderId=" + orderId);

                } catch (Exception e) {
                    con.rollback();
                    throw e;
                } finally {
                    con.setAutoCommit(true);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(
                "Order placement failed", e);
        }
    }
}




