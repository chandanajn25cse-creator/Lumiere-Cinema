
package com.lumiere;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/DBTestServlet")
public class DBTestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (Connection con = DBConnection.getConnection()) {

            if (con != null) {
                response.getWriter().println(
                    "<h1>Database Connected Successfully!</h1>"
                );
                response.getWriter().println(
                    "<p>Lumiere Cinema is connected to MySQL.</p>"
                );
            } else {
                response.setStatus(500);
                response.getWriter().println(
                    "<h1>Database Connection Failed!</h1>"
                );
            }

        } catch (Exception e) {
            response.setStatus(500);
            response.getWriter().println(
                "<h1>Database Error: " + e.getMessage() + "</h1>"
            );
        }
    }
}
