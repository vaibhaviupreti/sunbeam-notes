package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import com.sunbeam.daos.CandidateDao;
import com.sunbeam.daos.CandidateDaoImpl;
import com.sunbeam.pojos.Candidate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/edit")
public class EditCandidateServlet extends HttpServlet{
 @Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//	 processRequest(req, resp);
	 int candid = Integer.parseInt(req.getParameter("candid"));
	 Candidate cand = null;
	 try(CandidateDao cDao = new CandidateDaoImpl()){
			cand = cDao.findById(candid);		 
		 }catch(Exception e) {
			 e.printStackTrace();
	 		 throw new ServletException(e);
		 }
		 resp.setContentType("text/html");
			PrintWriter out = resp.getWriter();
			out.println("<html>");
			out.println("<head>");
			out.println("<title>Edit</title>");
			out.println("</head>");
			out.println("<body>");

//			ServletContext app = req.getServletContext();
//			String title = app.getInitParameter("appTitle");
//			out.println("<h1>" + title + "</h1> <hr/>");
			
			out.println("<h2>Edit Candidate</h2>");
			
			// get username from cookie and display it
//			String userName = "";
//			Cookie[] arr = req.getCookies();
//			if(arr != null) {
//				for (Cookie c : arr) {
//					if(c.getName().equals("uname"))
//						userName = c.getValue();
//				}
//			}
//			out.println("Hello, " + userName + "<hr/>");
			
			// show candidate info in html form
			out.println("<form method='post' action='edit'>");
			out.printf("<input type='hidden' name='id' value='%d' readonly/> <br/>\n", cand.getId());
			out.printf("Name: <input type='text' name='name' value='%s'/> <br/><br/>\n", cand.getName());
			out.printf("Party: <input type='text' name='party' value='%s'/> <br/><br/>\n", cand.getParty());
			out.printf("Votes: <input type='text' name='votes' value='%d' readonly/> <br/><br/>\n", cand.getVotes());
			out.println("<input type='submit' value='Update Candidate'/>");
			out.println("</form>");
			out.println("<a href='result'>Back</a>");
			out.println("</body>");
			out.println("</html>");
	 }

 
 @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//	 get candidate from submitted form
	 int candID  = Integer.parseInt(req.getParameter("id")); //sent via query params url
	 String name = req.getParameter("name");
	 String party = req.getParameter("party");
	 int votes = Integer.parseInt(req.getParameter("votes"));
	 try(CandidateDao cDao= new CandidateDaoImpl()){
		 Candidate c = new Candidate(candID, name, party, votes);
		 int saveRes = cDao.update(c);
		 System.out.println("candidate saved with " + saveRes);
		 resp.setContentType("text/html");
			PrintWriter out = resp.getWriter();
			out.println("<html>");
			out.println("<head>");
			out.println("<title>Edit</title>");
			out.println("</head>");
			out.println("<body>");
			out.println("</body>");
			out.println("</html>");
	 }catch(Exception e) {
		 e.printStackTrace();
		 throw new ServletException(e);
	 }
//	 redirect to result page after login
	 req.getServletContext().getRequestDispatcher("/result").forward(req, resp);
	
	}															
 protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	
 }
 
}























