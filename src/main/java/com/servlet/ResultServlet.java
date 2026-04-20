//10.b Build an Application to get Rollno, Studentname, Sub1, Sub2, Sub3, Sub4 and Sub5  
//through JSP called index.jsp with client sided validation and submit to the servlet 
//called ResultServlet and process all the fields with server sided validation and 
//display all the data along with result ( Pass if all subjects greater than 40%) 
//and Average marks through result.jsp with a link to move to the client side




package com.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ResultServlet")
public class ResultServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	// 🔹 Handles direct URL access (GET)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("index.jsp"); // redirect to form
    }

    // 🔹 Handles form submission (POST)
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String roll = request.getParameter("rollno");
        String name = request.getParameter("studentname");

        int marks[] = new int[5];
        String message = "";
        boolean valid = true;
        boolean pass = true;

        int total = 0;

        // Validation
        if (roll == null || roll.isEmpty() || name == null || name.isEmpty()) {
            message = "Roll No and Name are required!";
            valid = false;
        }

        try {
            for (int i = 0; i < 5; i++) {
                marks[i] = Integer.parseInt(request.getParameter("sub" + (i + 1)));

                if (marks[i] < 0 || marks[i] > 100) {
                    throw new Exception();
                }

                if (marks[i] < 40) {
                    pass = false;
                }

                total += marks[i];
            }
        } catch (Exception e) {
            message = "Invalid marks entered!";
            valid = false;
        }

        double avg = total / 5.0;

        if (valid) {
            message = "Result Calculated Successfully";
        }

        // Send data to JSP
        request.setAttribute("roll", roll);
        request.setAttribute("name", name);
        request.setAttribute("marks", marks);
        request.setAttribute("average", avg);
        request.setAttribute("result", pass ? "PASS" : "FAIL");
        request.setAttribute("message", message);

        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }
}