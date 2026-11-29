package com.sunbeam;

import com.sunbeam.daos.UserDao;
import com.sunbeam.daos.UserDaoImpl;
import com.sunbeam.pojos.User;

public class LoginBean {
 private String email;
 private String passwd;
 private User user;
 
 public LoginBean() {
	
}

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
//method
public void authenticate() throws Exception {
    try(UserDao dao = new UserDaoImpl()) {
        User dbUser = dao.findByEmail(email);
        if(dbUser != null && dbUser.getPasswd().equals(passwd))
            user = dbUser;
        else
            user = null;
    }
}

public User getUser() {
    return user;
}

public String getRole() {
    return user != null ? user.getRole() : null;
}

}
