package com.ums.service;

import java.util.List;

import com.ums.dtos.ApiResponse;
import com.ums.entities.User;

public interface UserService {
//get all users
	List<User> getAllUsers();

	String addUser(User user);

	ApiResponse deleteUserDetails(Long userId);

	User getUserDetails(Long userId);

	ApiResponse updateDetails(Long id, User user);
}
