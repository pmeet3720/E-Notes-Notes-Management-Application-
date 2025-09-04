package com.royal.controller;

import java.io.IOException;

import com.royal.bean.UserBean;
import com.royal.dao.UserDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class InsertUserServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("InsertUserServlet --> doGet()");
		
		UserBean ubean = (UserBean)request.getAttribute("ubean");
		
		int rowsAffected = UserDao.insertUser(ubean);
		
		RequestDispatcher rd = null;
		
		if(rowsAffected > 0) {
			System.out.println("User successfully registered in DB. "+rowsAffected);
			request.setAttribute("success", "<font color='green'>Registration successfull..<a href='login.jsp'>Click here to login</a></font>");
			rd = request.getRequestDispatcher("register.jsp");
		}else {
			System.out.println("User registeration failed. "+rowsAffected);
			rd = request.getRequestDispatcher("register.jsp");
		}
		rd.forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
