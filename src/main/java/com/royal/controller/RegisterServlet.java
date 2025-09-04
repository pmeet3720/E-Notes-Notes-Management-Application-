package com.royal.controller;

import java.io.IOException;

import com.royal.bean.UserBean;
import com.royal.dao.UserDao;
import com.royal.util.StringUtils;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name = request.getParameter("username");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		boolean flag = false;
		
		UserBean ubean = new UserBean();
		
		if(!StringUtils.isValidString(name)) {
			flag = true;
			request.setAttribute("nameErr", "<font color='red'>Please enter valid username.</font");
		}else {
			ubean.setUsername(name);
		}
		
		if(!StringUtils.isValidString(email)) {
			flag = true;
			request.setAttribute("emailErr", "<font color='red'>Please enter valid email.</font");
		}else {
			ubean.setEmail(email);
		}
		
		if(!StringUtils.isValidString(password)) {
			flag = true;
			request.setAttribute("pwdErr", "<font color='red'>Please enter valid password.</font");
		}else {
			ubean.setPassword(password);
		}
		
		RequestDispatcher rd = null;
		request.setAttribute("ubean", ubean);
		
		if(flag) {
			rd = request.getRequestDispatcher("register.jsp");
		}else {
			rd = request.getRequestDispatcher("insertUserServlet");
		}
		
		rd.forward(request, response);
		
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
