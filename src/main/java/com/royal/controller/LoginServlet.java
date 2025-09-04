package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.royal.bean.UserBean;
import com.royal.dao.UserDao;
import com.royal.util.StringUtils;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		System.out.println("loginServlet");
		
		RequestDispatcher rd = null;
		
		UserBean ubean = UserDao.getUserRecordByEmail(email);
		
		if((!StringUtils.isValidString(email)) && (!StringUtils.isValidString(password))) {
			request.setAttribute("loginCrdErr", "Login Credentials Invalid,\n\tPLease enter valid Username and Password");
			rd = request.getRequestDispatcher("login.jsp");
		}else {
			if(UserDao.authenticateUser(email.trim(), password.trim())) {
				HttpSession session = request.getSession();
				session.setAttribute("username", ubean.getUsername());
				session.setAttribute("userid", ubean.getId());
				
				System.out.println("login successfull.");
//					response.sendRedirect("index.jsp");
				request.setAttribute("loginSuccess", "<font color='green'>Login Successfull...</font>");
				rd = request.getRequestDispatcher("index.jsp");
			}else {
				System.out.println("Invalid login Credentials.");
				request.setAttribute("loginCrdErr", "Login Credentials Invalid,\n\tUser is not registered");
				rd = request.getRequestDispatcher("login.jsp");
			}
			
			rd.forward(request, response);
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
