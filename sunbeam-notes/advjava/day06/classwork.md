##logout.jsp
   #session.invalidate

##FindCandidate for edit 
  #editcand.jsp(implement)
  findcandidatebean.java(implement) 


##Update Candidate 
 #savecandidatebean.java(implemented)
 #savecand.jsp(implemented)
 #result.jsp( $param.msg)  
 #editcand.jsp --hidden form field ( op) 
 
##new Candidate Added
 #savecandidatebean.java(implemented addCandidate)
 #newcand.jsp(implemented)
 #result.jsp(href --> newcand.jsp--> add candidate)
 #savecand.jsp --> (when -- test --> 'add') 

##web.xml
  #context-param
  #implemented initparam ( all jsp pages)  