package com.Sarth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class Servlet2
 */
public class Servlet2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Servlet2() {
        super();
        // TODO Auto-generated constructor stub
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		
		Cookie cookies[]=request.getCookies();
		String formDataValue=null;
		 if (cookies!=null) {
			 for(Cookie cookie:cookies) {
				 if("Data".equals(cookie.getName())) {
					 formDataValue=cookie.getValue();
					 break;
				 }
			 }
			 
		 }
		 response.getWriter().println("<html><body><h2>Form Data:</h2>");
		 if(formDataValue!=null) {
			 String[] formDataArray=formDataValue.split("\\|");
			 response.getWriter().println("<p>Name:" +formDataArray[0]+ "</p>");
			 response.getWriter().println("<p>Email:" +formDataArray[1]+ "</p>");
			 response.getWriter().println("<p>Gender:" +formDataArray[2]+ "</p>");
			 response.getWriter().println("<p>Address:" +formDataArray[3]+ "</p>");
		 	}else {
				 response.getWriter().println("<p>No form data </p>");

		 	}
		 
		 
	    }

}