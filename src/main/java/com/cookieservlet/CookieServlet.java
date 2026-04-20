//8a. Build a servlet program to create a cookie to get your name through text box 
//and press submit button( through HTML) to display the message by greeting Welcome
//back your name ! , you have visited this page n times ( n = number of your visit )
//and demonstrate the expiry of cookie also


package com.cookieservlet;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

// Step 2: Create servlet class
@WebServlet("/CookieServlet")

public class CookieServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    // Step 3: Handle GET request
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Step 4: Get user input
        String userName = request.getParameter("userName");

        String existingUser = null;
        int count = 0;

        // Step 5: Read existing cookies
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("user")) {
                    existingUser = cookie.getValue();
                }
                if (cookie.getName().equals("count")) {
                    count = Integer.parseInt(cookie.getValue());
                }
            }
        }

        // Step 6: First time login
        if (userName != null && !userName.isEmpty()) {
            existingUser = userName;
            count = 1;
        } else if (existingUser != null) {
            count++; // increment visit count
        }

        // Step 7: Create cookies
        if (existingUser != null) {
            Cookie userCookie = new Cookie("user", existingUser);
            Cookie countCookie = new Cookie("count", String.valueOf(count));

            // Step 8: Set expiry time (30 seconds)
            userCookie.setMaxAge(30);
            countCookie.setMaxAge(30);

            response.addCookie(userCookie);
            response.addCookie(countCookie);
        }

        // Step 9: HTML Response
        out.println("<html>");
        out.println("<head><title>Cookie Example</title></head>");
        out.println("<body>");

        if (existingUser != null) {

            out.println("<font color=blue><h2>Welcome back, " + existingUser + "!</h2></font>");
            out.println("<font color=magenta><h2>You have visited this page " + count + " times!</h2></font>");

            // Step 10: Display all cookies
            out.println("<h3>List of Cookies:</h3>");
            if (cookies != null) {
                for (Cookie c : cookies) {
                    out.println("<p>" + c.getName() + " = " + c.getValue() + "</p>");
                }
            }

            out.println("<br><a href='CookieServlet'>Refresh</a>");

        } else {
            out.println("<h2 style='color:red;'>Welcome Guest! Please enter your name</h2>");
            out.println("<form action='CookieServlet' method='get'>");
            out.println("Enter your name: <input type='text' name='userName'>");
            out.println("<input type='submit' value='Submit'>");
            out.println("</form>");
        }

        out.println("</body></html>");
    }

    // Step 11: Handle POST (Logout / Delete Cookie)
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Delete cookies
        Cookie user = new Cookie("user", "");
        Cookie count = new Cookie("count", "");

        user.setMaxAge(0);
        count.setMaxAge(0);

        response.addCookie(user);
        response.addCookie(count);

        response.sendRedirect("CookieServlet");
    }
}