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

public class UpdateNoteServlet extends HttpServlet{
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String title = request.getParameter("title");
		String description = request.getParameter("description");
		
		HttpSession session = request.getSession(false);
		
		int id = (int)session.getAttribute("userid");
		
		int noteid = Integer.parseInt(request.getParameter("id"));
		
		UserNoteBean unbean = new UserNoteBean();
		unbean.setUserid(id);
		unbean.setId(noteid);
		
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
			request.setAttribute("editErr", "<font color='red'>Note edit failed please try again.</font>");
			rd = request.getRequestDispatcher("editnote.jsp");
			
		}else {
			int rowsAffected = UserDao.updateNoteRecord(unbean);
			
			if(rowsAffected > 0) {
				System.out.println("note updated successfully in DB. "+rowsAffected);
//				rd = request.getRequestDispatcher("listNoteServlet");
				request.setAttribute("editSuccess", "<font color='green'>Note edited Successfully.</font>");
				rd = request.getRequestDispatcher("editnote.jsp");
			}else {
				System.out.println("Note edit failed. "+rowsAffected);
				rd = request.getRequestDispatcher("editnote.jsp");
			}
		}
		rd.forward(request, response);
		
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
