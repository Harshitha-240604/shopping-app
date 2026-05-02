package com.app;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h1>🛒 Products List</h1>");
        out.println("<ul>");
        out.println("<li>Phone - ₹15000</li>");
        out.println("<li>Laptop - ₹55000</li>");
        out.println("<li>Headphones - ₹2000</li>");
        out.println("</ul>");

        out.println("<a href='index.html'>Go Back</a>");
    }
}