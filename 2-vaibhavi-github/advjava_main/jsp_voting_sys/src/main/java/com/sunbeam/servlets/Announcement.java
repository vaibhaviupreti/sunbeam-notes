package com.sunbeam.servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/announce")
public class Announcement extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequests(req, resp);
		
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequests(req, resp);
		
	}
	protected void processRequests(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//
		String amsg = req.getParameter("ann");
		 if (amsg != null && !amsg.trim().isEmpty()) {
	            req.getServletContext().setAttribute("annmsg", amsg);
	        }
		resp.sendRedirect("result");
	}
}
