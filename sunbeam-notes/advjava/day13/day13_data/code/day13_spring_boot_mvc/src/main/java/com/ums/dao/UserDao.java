package com.ums.dao;

import java.util.List;

import com.ums.entities.User;

public interface UserDao {
//get all users
	List<User> getAllUsers();

	String deleteUserDetails(User user);
	
	User getUserDetails(Long uid);
}
