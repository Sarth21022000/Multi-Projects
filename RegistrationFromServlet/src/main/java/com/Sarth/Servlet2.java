package com.Sarth;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class Servlet1
 */
public class Servlet2 extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");

        // Get the current session, or create a new one if it doesn't exist
        HttpSession session = request.getSession(true);

        // Get the current count from the session, defaulting to 0 if not present
        Integer count = (Integer) session.getAttribute("submitCount");
        if (count == null) {
            count = 0;
        }

       
        count++;

        session.setAttribute("submitCount", count);

        response.getWriter().println("<html><head><title>Home Page</title></head><body>");
        response.getWriter().println("<h1>Welcome to the Home Page</h1>");
        response.getWriter().println("<p>Submit button has been clicked " + count + " times.</p>");
        response.getWriter().println(" <a href=\"NewFile.html\">form</a>");
        response.getWriter().println("</body></html>");
    }
}
