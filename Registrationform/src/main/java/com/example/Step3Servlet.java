package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class Step3Servlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String college = request.getParameter("college");
        String branch = request.getParameter("branch");
        String skills = request.getParameter("skills");

        if(name == null || email == null){
            response.sendRedirect("step1.html");
            return;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Registration Summary</h2>");

        out.println("Name: " + name + "<br>");
        out.println("Email: " + email + "<br>");
        out.println("College: " + college + "<br>");
        out.println("Branch: " + branch + "<br>");
        out.println("Skills: " + skills + "<br>");
    }
}