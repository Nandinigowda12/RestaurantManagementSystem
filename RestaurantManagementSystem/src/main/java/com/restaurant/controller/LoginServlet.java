package com.restaurant.controller;


import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.restaurant.util.DBConnection;
import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String sql = "SELECT user_id, name, email, password, role "
                   + "FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new ServletException("Database connection failed");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, email);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        String hashedPassword = rs.getString("password");

                        if (BCrypt.checkpw(password, hashedPassword)) {

                            HttpSession session = request.getSession();

                            session.setAttribute("userId",
                                    rs.getInt("user_id"));

                            session.setAttribute("userName",
                                    rs.getString("name"));

                            session.setAttribute("userEmail",
                                    rs.getString("email"));

                            session.setAttribute("userRole",
                                    rs.getString("role"));

                            response.sendRedirect(
                                    request.getContextPath() + "/menu.jsp");

                        } else {
                            request.setAttribute("error",
                                    "Invalid email or password");

                            request.getRequestDispatcher("/login.jsp")
                                   .forward(request, response);
                        }

                    } else {
                        request.setAttribute("error",
                                "Invalid email or password");

                        request.getRequestDispatcher("/login.jsp")
                               .forward(request, response);
                    }
                }
            }

        } catch (Exception e) {
            throw new ServletException("Login failed", e);
        }
    }
}


