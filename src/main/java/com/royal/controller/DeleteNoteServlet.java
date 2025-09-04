package com.royal.controller;

import java.io.IOException;

import com.royal.dao.UserDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DeleteNoteServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		
		int rowsAffected = UserDao.deleteNote(id);
		
		RequestDispatcher rd = null;
		
		if(rowsAffected > 0) {
			System.out.println("Note deleted successfully. "+rowsAffected);
			request.setAttribute("successDelete", "<font color='green'>Note Deleted Successfully.</font>");
			rd = request.getRequestDispatcher("listNoteServlet");
			
		}else {
			System.out.println("Note deletion failed. "+rowsAffected);
			rd = request.getRequestDispatcher("listnotes.jsp");
		}
		
		rd.forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}
	

}
