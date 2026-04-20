//8b. Build a servlet program to  create a cookie to get your name through 
//text box and press submit button( through HTML)  to display the message by 
//greeting Welcome back your name ! , you have visited this page n times 
//( n = number of your visit )  along with the list of cookies and its setvalues 
//and demonstrate the expiry of cookie also. 


package com.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/CookieServlet")
public class CookieServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String userName = request.getParameter("userName");

        int visitCount = 0;
        String existingUser = null;

        // 🔹 Read existing cookies
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {

                if (c.getName().equals("user")) {
                    existingUser = c.getValue();
                }

                if (c.getName().equals("count")) {
                    visitCount = Integer.parseInt(c.getValue());
                }
            }
        }

        // 🔹 If user submits name → create cookies
        if (userName != null && !userName.isEmpty()) {
            existingUser = userName;
            visitCount = 0;
        }

        // 🔹 Increase visit count
        if (existingUser != null) {
            visitCount++;
        }

        // 🔹 Create/Update cookies
        if (existingUser != null) {

            Cookie userCookie = new Cookie("user", existingUser);
            Cookie countCookie = new Cookie("count", String.valueOf(visitCount));

            // Expiry: 60 seconds
            userCookie.setMaxAge(60);
            countCookie.setMaxAge(60);

            response.addCookie(userCookie);
            response.addCookie(countCookie);
        }

        // 🔹 HTML Output
        out.println("<html><body>");

        if (existingUser != null) {
            out.println("<h2 style='color:blue;'>Welcome back, " + existingUser + "!</h2>");
            out.println("<h3 style='color:green;'>You have visited this page "
                    + visitCount + " times</h3>");
        } else {
            out.println("<h3 style='color:red;'>First time user! Enter your name</h3>");
        }

        // 🔹 Display ALL cookies
        out.println("<h3>List of Cookies:</h3>");

        if (cookies != null) {
            out.println("<table border='1'>");
            out.println("<tr><th>Cookie Name</th><th>Value</th></tr>");

            for (Cookie c : cookies) {
                out.println("<tr>");
                out.println("<td>" + c.getName() + "</td>");
                out.println("<td>" + c.getValue() + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
        } else {
            out.println("<p>No cookies found</p>");
        }

        // 🔹 Form again
        out.println("<br><form action='CookieServlet' method='get'>");
        out.println("Enter Name: <input type='text' name='userName'>");
        out.println("<input type='submit' value='Submit'>");
        out.println("</form>");

        out.println("</body></html>");
    }
}