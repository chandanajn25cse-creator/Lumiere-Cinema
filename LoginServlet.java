
package com.lumiere;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String sql = "SELECT id, name, role FROM users "
                   + "WHERE email = ? AND password = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new ServletException("Database connection failed.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, email);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        HttpSession session = request.getSession();

                        session.setAttribute("userId", rs.getInt("id"));
                        session.setAttribute("userName", rs.getString("name"));
                        session.setAttribute("role", rs.getString("role"));

                        if ("ADMIN".equals(rs.getString("role"))) {
                            response.sendRedirect("admin.html");
                        } else {
                            response.setContentType("text/html;charset=UTF-8");

                            response.getWriter().println(
                                "<script>" +
                                "sessionStorage.setItem('lumiereLoggedIn','true');" +
                                "window.location.replace('index.html');" +
                                "</script>"
                            );
                        }

                    } else {
                        response.sendRedirect("login.html?error=invalid");
                    }
                }
            }

        } catch (Exception e) {
            throw new ServletException("Login error", e);
        }
    }
}
