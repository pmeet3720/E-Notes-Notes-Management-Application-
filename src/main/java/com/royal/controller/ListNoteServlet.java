package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.royal.bean.UserNoteBean;
import com.royal.dao.UserDao;
import com.royal.util.SortNoteByDate;
import com.royal.util.SortNoteByName;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ListNoteServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
//		out.println("ListNoteServlet-->doGet()");
		System.out.println("ListNoteServlet");
		
		HttpSession session = request.getSession(false);
		RequestDispatcher rd = null;
		
		if(session != null && session.getAttribute("username")!=null) {
			int id = (int)session.getAttribute("userid");
			
			ArrayList<UserNoteBean> unotes = (ArrayList<UserNoteBean>)UserDao.getNoteRecords(id);
			
			Collections.sort(unotes, new SortNoteByDate());
		
			request.setAttribute("notes", unotes);
			rd = request.getRequestDispatcher("listnotes.jsp");
			
			System.out.println("inside session if");
			
		}else {
			request.setAttribute("loginErr", "<font color='green'>Please login with valid credentials.</font>");
			rd = request.getRequestDispatcher("login.jsp");
		}
		rd.forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
