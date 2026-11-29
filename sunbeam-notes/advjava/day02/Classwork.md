#create home.html -- web.xml -- make entry welcomefile -- home.html 

#create the home.html for all requests 

#( create the project secondapp)

#create FirstServlet-class(/first) 
  - simple get-request using href 
  - simple post-request using form tage  (submit) 

#create SecondServlet(/second) 
   - create processRequest ( use req.getMethod()) ) 

#Third Servlet - get and post method using form
    - req.getAttr() method 
   - processRequest ( use req.getMethod()) )
   - req.getparameter -- fruit 

#Fruit DB SERVLET (/fruitdb)
#ServletConfig
System.out.println("FruitDbServlet.init() called");
String DB_DRIVER = "com.mysql.cj.jdbc.Driver"; 
String DB_URL = "jdbc:mysql://localhost:3306/test"; 
String DB_USER = "root";
String DB_PASSWD = "manager";
 

##FruitDbXMLServlet (/fruitdbxml)(servlet-mapping) 

##Create project - voting_servlets 

#- Create index.html 
- Create loginServlet -- use UserDao
 // if -- login failed
       // HTML CODE 

#Create CandidateListServlet
        - use CandidateDao  ( findAll) -- Create the list 
        
