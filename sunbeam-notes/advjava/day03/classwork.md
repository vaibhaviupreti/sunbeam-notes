##ResultServlet
# login Servlet -- if role admin go to resultServlet  
# Create the resultServlet
# - use CandidateDao -- call method findall 
HTML 
====================================================================
## RequestDispatched instead resp.sendRedirect(login Servlet) -- ResultServlet 

=======================================================
##  cookie 
## loginServlet -- create the cookie and send back to the client( login succesf) 
## candidateList -- cookie 
#  ResultServlet -- access the cookie (Candidates , result)

==========================================================

## logout Servlet -- Destroying the cookie 
HTML CODE 
============================================
Creating the session 
## loginServlet -- Create session using getSession (after cookie) 
## create the VoteServlet
    # // get current user from session
    # if user-status is true (already voted) 
      
    # // change user status(setstatus) ,  update in database (UserDao , update) 
    # // get candidate id from prev page (getParameter) 
         //increment the candidate votes ( use CandidateDao , incrVote()) 
         // show message to user
	
## logoutServlet -- Destroy the session -- using invalidate
=======================================

## session config
<session-config>
  	<session-timeout>30</session-timeout>
  	<cookie-config>
  		<name>SID</name>
  	</cookie-config>
  	<tracking-mode>COOKIE</tracking-mode>
</session-config>

===========================================

## DeleteCandidateServlet
   
   #ResultServlet ( inside the candidate query string ) 
   out.printf("<a href='delcand?candid=%d'><img src='images/delete.png' alt='Delete' height='25px'></a>\n", cand.getId());	
   

## DeleteCandidateServlet
    #getParameter - candid 	    
	#use CandDao -- delete by ID 
        #go to resultServlet ( inside dao) (requestDispatcher) 
    
===========================================================
// create deleted msg and add to current req
###DeleteMessage using requestAttribute 
  ##DeleteCandidateServlet  
  ##ResultServlet  -- access here 
    
===================================================

## create announcement.html 

## create announcement servlet -- 
   #get announcement from prev page(getpara)
   #store announcement in servlet context -- attribute	
   #// go to result servlet 

## access servletcontext (cokki)
// get announcement from servlet context and display it.

======================================================================== 


