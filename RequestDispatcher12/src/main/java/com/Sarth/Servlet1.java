package com.Sarth;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class Servlet1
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

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
response.setContentType("text/html");
		
		String name=request.getParameter("username");
		String Email=request.getParameter("email");
		String Gender=request.getParameter("gender" );
		String Address=request.getParameter("address" );
		
		String cookieValue=name + "|" +Email + "|" + Gender + "|" + Address;
		Cookie formData= new Cookie("Data",cookieValue);
		response.addCookie(formData);
		response.sendRedirect("Servlet2");;
				
				
				
//		Cookie cookie =new Cookie(name +"name" + Email +"email" + Gender +"gender" + Address +"address", Address);
//		response.addCookie(cookie);
//		cookie.setMaxAge(24*60*60);
//		response.sendRedirect("Servlet2");	
		}	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		doGet(request, response);
//	}

}

