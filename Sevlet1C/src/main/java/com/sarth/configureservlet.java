package com.sarth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


public class configureservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	 private int maxRetryAttempts; 
	    private String fallbackMessage; 
	    
	    @Override
	    public void init() throws ServletException {
	        maxRetryAttempts = Integer.parseInt(getInitParameter("maxRetryAttempts"));
	        fallbackMessage = getInitParameter("fallbackMessage");
	    }
	    
	    @Override
	    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	            throws ServletException, IOException {
	        
	        try {
	            int currentRetry = 0;
	            while (currentRetry < maxRetryAttempts) {
	               
	                System.out.println("Current Retry: " + currentRetry);
	                currentRetry++;
	            }
	            response.getWriter().println("Action performed successfully!");
	        } catch (Exception e) {
	            response.getWriter().println("Error: " + e.getMessage());
	            response.getWriter().println("Fallback Message: " + fallbackMessage);
	        }
	    }
	}