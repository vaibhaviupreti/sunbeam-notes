package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.sunbeam.daos.CandidateDao;
import com.sunbeam.daos.CandidateDaoImpl;
import com.sunbeam.pojos.Candidate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	processRequest(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	// TODO Auto-generated method stub
    	processRequest(req, resp);
    }
    
    protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
    	List<Candidate> list= new ArrayList<Candidate>();
    	try(CandidateDao candidateDao = new CandidateDaoImpl()){
    		list = candidateDao.findAll();
    	} catch(Exception e) {
    		e.printStackTrace();
    		throw new ServletException(e);
    	}
    	
    	resp.setContentType("text/html");
    	PrintWriter out = resp.getWriter();
    	out.println("<html>");
		out.println("<head>");
		out.println("<title>candidate details</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h2>Candidate Details</h2>");
		out.println("<table border='1' cellpadding='10' cellspacing='7'>");
		out.println("<tr>");
	    out.println("<th>Candidate</th>");
	    out.println("<th>Party</th>");
	    out.println("<th>Votes</th>");
	    out.println("<th>Action</th>");
	    out.println("</tr>");   	    
	    for(Candidate cand:list) {
	    	out.println("<tr>");
		    out.printf("<td>%s</td>",cand.getName());
		    out.printf("<td>%s</td>",cand.getParty());
		    out.printf("<td>%s</td>",cand.getVotes());
		    out.printf("<td><input type='submit' value='edit'/><input type='submit' value='delete'/></td>");
		    out.println("</tr>");
	    }
	    out.println("</table>");		
	    out.println("</body>");
		out.println("</html>");
    }

}
