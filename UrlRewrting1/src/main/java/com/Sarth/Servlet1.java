package com.Sarth;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class RewritingServlet
 */
public class Servlet1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Servlet1() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
	HttpSession session = request.getSession(true);
	
	Integer count = (Integer) session.getAttribute("count");
	if(count==null) {
		count=1;
		}else {
			count=count+1;
		}
	session.setAttribute("count", count);
	response.setContentType("text/html");
	PrintWriter out = response.getWriter();
	out.println("<html><head><title>Url rew</title></head><body>");
	out.println("<h1>url</h1>");
	if(count==1) {
		out.println("<p>welcome</p>");
			
	}else {
		out.println("<p>Numer of visit</p>");
		out.println("<p>Thank you visit visit</p>");
	}
	out.println("</body></html>");
	}
	

}
