#delete candidate Servlet (add ) 
   - using ServletContext ctx -- RequestDispatcher rd 
     

------------------------------------------------------------------------
#// get announcement from servlet context and display it.
   #candidateList 

-----------------------------------------------------------------------------
#add context-param in web.xml 
 - getServlet context , use getinitParameter() 
 - use ServletContext   
 

-------------------------------------------------------------------------------------

------------------------------------------------------------------------------------------

#EditCandidateServlet - show the data ( use the candDao -- findByid) (get method)
  - // get candidate id (from query string)
  - // find candidate in database

-------------------------------------------------------------------------------------------

#EditCandidateServlet
update code (post method)
 #get candidate details from submitted form - req params ( id , name ,party , votes) (String to int) (getparam) 
 #update candidate in database ( excp chain) (Use canddao) (updatequery) 
 #go to resultServlet (req_disp ctx) 

-------------------------------------------------------------------------------------

#EditCandidateServlet 
