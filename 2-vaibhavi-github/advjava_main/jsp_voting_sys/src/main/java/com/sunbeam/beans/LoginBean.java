package com.sunbeam.beans;
import com.sunbeam.daos.UserDao;
import com.sunbeam.daos.UserDaoImpl;
import com.sunbeam.pojos.User;

public class LoginBean {
 private String email;
 private String passwd;
 private User user;
 private String message;
 
public LoginBean() {}

public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}

public String getPasswd() {
	return passwd;
}
public void setPasswd(String passwd) {
	this.passwd = passwd;
}
public void setUser(User user) {
	this.user = user;
}
public User getUser() {
	return user;
}

public String getRole() {
    return user != null ? user.getRole() : null;
}

public String getMessage() {
    return message;
}
public void authenticate() throws Exception {
    try(UserDao dao = new UserDaoImpl()) {
        User dbUser = dao.findByEmail(email);
        if(dbUser != null && dbUser.getPasswd().equals(passwd))
        {
        	 user = dbUser;
         	 message = "User does not exist!";
        }
        else
            user = null; message="Logged in Successfully!";
    }catch (Exception e) {
		e.printStackTrace();
	}
}
}
