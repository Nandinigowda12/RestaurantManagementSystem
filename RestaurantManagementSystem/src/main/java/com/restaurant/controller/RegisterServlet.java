
package com.restaurant.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.restaurant.util.DBConnection;
import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");

        try {
            String hashedPassword =
                    BCrypt.hashpw(password, BCrypt.gensalt());

            String sql = "INSERT INTO users "
                    + "(name, email, password, phone) "
                    + "VALUES (?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, hashedPassword);
                ps.setString(4, phone);

                int result = ps.executeUpdate();

                if (result > 0) {
                    response.sendRedirect(
                        request.getContextPath()
                        + "/login.jsp?success=registered");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();

            response.sendRedirect(
                request.getContextPath()
                + "/register.jsp?error=registration");
        }
    }
}
