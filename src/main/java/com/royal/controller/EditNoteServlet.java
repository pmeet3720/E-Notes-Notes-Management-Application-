package com.royal.controller;

import java.io.IOException;

import com.royal.bean.UserNoteBean;
import com.royal.dao.UserDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class EditNoteServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		
		UserNoteBean unbean = UserDao.getNoteRecordByIdForEdit(id);
		
		RequestDispatcher rd = null;
		
		if(unbean != null) {
			request.setAttribute("unbean", unbean);
			rd = request.getRequestDispatcher("editnote.jsp");
		}else {
			request.setAttribute("fetchErr", "<font color='green'>Record failed to fetch from DB.</font>");
			rd = request.getRequestDispatcher("listNoteServlet");
		}
		
		rd.forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
