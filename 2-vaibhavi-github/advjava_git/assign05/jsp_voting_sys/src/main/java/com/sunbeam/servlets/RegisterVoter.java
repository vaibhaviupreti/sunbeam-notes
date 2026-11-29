package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;

import com.sunbeam.daos.UserDao;
import com.sunbeam.daos.UserDaoImpl;
import com.sunbeam.pojos.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterVoter extends HttpServlet{
//	@Override
//	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		processRequest(req, resp);
//	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {
	    processRequest(req, resp);
	}

	
	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException  {
		try(UserDao userDao =  new UserDaoImpl()){
			// get form data from query params
			String firstName = req.getParameter("firstName");
			String lastName  = req.getParameter("lastName");
			String email     = req.getParameter("email");
			String password  = req.getParameter("passwd");
			String birthStr  = req.getParameter("birth");
//			Date birth = Date.valueOf(birthStr);
			Date birth = null;
			if (birthStr != null && !birthStr.isEmpty()) {
			    birth = Date.valueOf(birthStr);
			}
			String statusStr = req.getParameter("status");
			String role      = req.getParameter("role"); 
			//populating user object
			User u = new User(0, firstName, lastName, email, password, birth,false, role);
			int x= userDao.save(u);
			resp.setContentType("text/html");
			PrintWriter out = resp.getWriter();
			out.printf("<h4>User inserted, id = %d</h4>", x);
			out.printf("<a href='/votingsys/index.html'>Click here to login.</a>");
			//	call method to save data 
		}catch(Exception e) {
			e.printStackTrace();
			throw new ServletException(e);
		}		
	}
}
