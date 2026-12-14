
package com.lumiere;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/BookingServlet")
public class BookingServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String movie = request.getParameter("movie");
        String seats = request.getParameter("seats");
        String count = request.getParameter("count");
        String amount = request.getParameter("amount");

        if (movie == null || seats == null ||
            count == null || amount == null) {

            response.sendError(400, "Missing booking details");
            return;
        }

        String url = "confirmation.html?movie="
                + URLEncoder.encode(movie, StandardCharsets.UTF_8)
                + "&seats="
                + URLEncoder.encode(seats, StandardCharsets.UTF_8)
                + "&count=" + count
                + "&amount=" + amount;

        response.sendRedirect(url);
    }
}
