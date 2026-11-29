###
 # com.sunbeam.daos(Dao,UserDao,UserDaoImpl , com.sunbeam.pojos(User) , com.sunbeam.util(Dbutil) ) 
 # create .jsp for Registeration(demo08.jsp) will all fields (type , name) 
 # create the RegistrationBean.java ( com.sunbeam.beans) 
	private String fname, lname, email, passwd, birth;
	private String role;
	private boolean status, regStatus; ( getter , setter) 
        implement registerUser() method 
  # Implement register.jsp 
	#jsp:useBean , jsp:setProperty 
        #call registerUser 
        #call getRegstatus using scriptlet 
  # Test 


---------------------------------------

###
 # create the LoginBean
	private String email;
	private String passwd;
	private User user; ( getter , setter) 

 # implement authenticate() 
 # implement login.jsp(use EL)  ( c:choose , c:when , (not empty) , (otherwise) 
 # use bean and setproperty
 # create .jsp for Login ( login.jsp) 
 # create demo09.jsp to test the login

### about jsp syntax .jsp cpy 
------------------------------------------------------------

====================================
Voting_jsp 
### 
  ## Implement LoginBean 
	private String email;
	private String passwd;
	private User user;
        implement authenticate() 
  ## implement login.jsp ( call authenticate() ) (c:choose) ( c:when , c:when , otherwise)  
    	if failed -- href -> index.jsp   
	if role is admin --> redirect to result.jsp ( c: redirect url) 
	if login success --> redirect to candlist.jsp 
       
      

### 
 ## create the page index.jsp (email ,password) 
    give link for newuser on index page (newuser.jsp)

 ## create the newuser.jsp ( fname, lname, email, passwd, birth)(register)
	
 ## Implement RegistrationBean
    private String fname, lname, email, passwd, birth;
    private String role;
    private boolean status, regStatus;
    implement registerUser() method (UserDao) 

 ## create the newuser.jsp ( fname, lname, email, passwd, birth)(register)

 ## create register.jsp 
	  # use RegistrationBean
	  # set status and role ( value) 
	  # call registerUser
	  # use (c:choose and c:otherwise only) (success or fail)(href)
          if registeration success (call regStatus) - > link for index.jsp (login here) 
          if failed -> link newuser.jsp (register again) 
	               link index.jsp( go to login) 
 ## TEST IT



### 
  ##Implement CandidateListBean
	private List<Candidate> candidateList;
	implement fetchCandidates() 

  ##Implement candlist.jsp (display all the candlist) ( call the method fetchCandidates)   
    ( call the method fetchCandidates)   
  ## use form tag , action -> Vote.jsp
     use c:for each ( var , items) , use inputtype = submit


### copy result.jsp (name , lastName not displayed) 

### 	 
	## login.jsp -- add scope (session) (bean creation) (scope="session")
	## create bean of loginBean add scope (session) 
           call jsp:getProperty -- candlist ( use bean) 

###
  ##Implement VoteBean
    private int candidateId;
    private User user;
    private boolean status;	
    implement registerVote() (UserDao(update user) , CandidateDao , 

  ##Implement vote.jsp 	
	#setProp (candidateId , param = candidate) and (user)
	# call register.vote() 
        #use simple(choose , otherwise)  -- c:choose and use c:when test ( call status if false -- congrats , registered ) 
	(otherwise --- if not give msg ( votenotregs) 
	#give href (logout.jsp) 

 





   