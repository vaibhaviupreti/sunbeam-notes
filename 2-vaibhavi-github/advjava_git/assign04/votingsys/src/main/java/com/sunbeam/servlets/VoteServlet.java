package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.http.HttpRequest;

import com.sunbeam.daos.CandidateDao;
import com.sunbeam.daos.CandidateDaoImpl;
import com.sunbeam.daos.UserDao;
import com.sunbeam.daos.UserDaoImpl;
import com.sunbeam.pojos.Candidate;
import com.sunbeam.pojos.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/vote")
public class VoteServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		processRequest(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		processRequest(req, resp);
	}
	
	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try(CandidateDao cDao = new CandidateDaoImpl();
				UserDao uDao = new UserDaoImpl()){
//			candidate
			int candId = Integer.parseInt(req.getParameter("candidate"));
			int voteStatus = cDao.incrVote(candId); //increment candidate vote
			System.out.println("votes status: " + voteStatus);
			
//			user
			User user = (User) req.getSession().getAttribute("user");
			if(user.isStatus()==true)
			{
				System.out.println("user has already voted!");
				resp.setContentType("text/html");
				PrintWriter out = resp.getWriter();
				out.println("<html>");
				out.println("<head>");
				out.println("<title>Vote window</title>");
				out.println("</head>");
				out.println("<body>");
				out.println("<h2>user has already voted!</h2>");
				out.println("<a href='logout'>Signout</a>");
				out.println("</body>");
				out.println("</html>");
			}
			else {
				user.setStatus(true);
				int status = uDao.update(user);
				if(status==1)
				{
					System.out.println("your vote has been registered successfully");
					resp.setContentType("text/html");
					PrintWriter out = resp.getWriter();
					out.println("<html>");
					out.println("<head>");
					out.println("<title>Vote window</title>");
					out.println("</head>");
					out.println("<body>");
					out.println("<h2>your vote has been registered successfully</h2>");
					out.println("<a href='logout'>Signout</a>");
					out.println("</body>");
					out.println("</html>");					
				}
				else
				{
					System.out.println("something went wrong!");
					resp.setContentType("text/html");
					PrintWriter out = resp.getWriter();
					out.println("<html>");
					out.println("<head>");
					out.println("<title>Vote window</title>");
					out.println("</head>");
					out.println("<body>");
					out.println("<h2>something went wrong!</h2>");
					out.println("<a href='index.html'>Login Again</a>");
					out.println("</body>");
					out.println("</html>");
				}
				
			
			}
			
		}catch( Exception e) {
			e.printStackTrace();
			throw new ServletException(e);			
		}
		
	}
	
}
