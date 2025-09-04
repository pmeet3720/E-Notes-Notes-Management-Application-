package com.royal.controller;

import java.io.IOException;

import com.royal.bean.UserNoteBean;
import com.royal.dao.UserDao;
import com.royal.util.StringUtils;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AddNoteServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		String title = request.getParameter("title");
		String description = request.getParameter("description");
		
		HttpSession session = request.getSession(false);
		
		int id = (int)session.getAttribute("userid");
		
		UserNoteBean unbean = new UserNoteBean();
		unbean.setUserid(id);
		
		boolean flag = false;
		
		if(!StringUtils.isValidString(title)) {
			flag = true;
			request.setAttribute("titleErr", "<font color='red'>Please enter valid title.</font>");
		}else {
			unbean.setTitle(title);
		}
		
		if(!StringUtils.isValidString(description)) {
			flag = true;
			request.setAttribute("descErr", "<font color='red'>Please enter valid description.</font>");
		}else {
			unbean.setDescription(description);
		}
		
		RequestDispatcher rd = null;
		request.setAttribute("unbean", unbean);
		
		if(flag) {
			rd = request.getRequestDispatcher("addnote.jsp");
		}else {
			int rowsAffected = UserDao.insertUserNote(unbean);
			
			if(rowsAffected > 0) {
				System.out.println("note added successfully in DB. "+rowsAffected);
//				rd = request.getRequestDispatcher("listNoteServlet");
				request.setAttribute("addSuccess", "<font color='green'>Note Added Successfully.</font>");
				rd = request.getRequestDispatcher("addnote.jsp");
			}else {
				System.out.println("DB-Error");
				rd = request.getRequestDispatcher("addnote.jsp");
			}
		}
		rd.forward(request, response);
		
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
