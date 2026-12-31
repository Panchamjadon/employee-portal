package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/")
public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        response.getWriter().println(
            "<html><body style='font-family:Arial;text-align:center;'>"
            + "<h1>Employee Portal</h1>"
            + "<h2>Welcome to Employee Portal Pancham Singh From Pay10</h2>"
            + "<p>Application deployed successfully using Jenkins CI/CD.</p>"
            + "</body></html>"
        );
    }
}
