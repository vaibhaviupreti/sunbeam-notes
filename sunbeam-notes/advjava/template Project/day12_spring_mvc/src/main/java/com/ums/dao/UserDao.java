package com.ums.dao;

import java.util.List;

import com.ums.entities.User;

public interface UserDao {
//get all users
	List<User> getAllUsers();

	void saveUser(User user);
}
