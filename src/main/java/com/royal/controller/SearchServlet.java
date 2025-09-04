package com.royal.controller;

import java.io.IOException;
import java.util.ArrayList;

import com.royal.bean.UserNoteBean;
import com.royal.dao.UserDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class SearchServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String query = request.getParameter("query");
//		System.out.println("Search: "+query);
		
		RequestDispatcher rd = null;
		
		HttpSession session = request.getSession(false);
		
		if(session != null && session.getAttribute("username")!=null) {
			int userid = (int)session.getAttribute("userid");
			ArrayList<UserNoteBean> notes = UserDao.searchNote(userid,query);
			
			if(notes != null && !notes.isEmpty()) {
				request.setAttribute("notes", notes);
			}else {
				request.setAttribute("searchErr", "<font color='red'>No matching note found.</font>");
			}
			
			rd = request.getRequestDispatcher("searchresult.jsp");
			rd.forward(request, response);
			
		}else {
			response.sendRedirect("login.jsp");
		}
		
	}
	
//	public static void main(String[] args) {
//		String query = "spring core";
//		String title = "Spring Framework (Core, MVC, Boot)";
//		
//		System.out.println(title.toLowerCase().contains(query.trim()));
//	}

}
