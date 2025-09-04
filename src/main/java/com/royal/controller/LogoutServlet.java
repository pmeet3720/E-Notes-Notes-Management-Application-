package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LogoutServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session4 = request.getSession(false);
		
		RequestDispatcher rd = null;
		
		if(session4 != null) {
			session4.invalidate();
		}
		
		System.out.println("logout successfull.");
		
		request.setAttribute("logoutSuccess", "<font color='green'>Logout successfull..</font>");
		rd = request.getRequestDispatcher("login.jsp");
		
		rd.forward(request, response);
		
//		response.getWriter().println("You've logged out successfully.");
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
