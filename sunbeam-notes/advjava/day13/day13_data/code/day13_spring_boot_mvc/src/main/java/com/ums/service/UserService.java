package com.ums.service;

import java.util.List;

import com.ums.entities.User;

public interface UserService {
//get all users
	List<User> getAllUsers();

	String deleteUserDetails(Long uid);
}
