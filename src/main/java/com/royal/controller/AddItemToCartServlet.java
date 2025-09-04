package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AddItemToCartServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session3 = request.getSession(false);
		
		if(session3 != null && session3.getAttribute("user") != null) {
			String user = (String)session3.getAttribute("user");
			PrintWriter out = response.getWriter();
			out.println("Item added to cart for user: "+user);
			
			response.sendRedirect("cart.jsp");
		}else {
			response.sendRedirect("login.jsp");
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
