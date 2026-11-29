package com.healthcare.service;

import java.util.List;

import com.healthcare.dtos.ApiResponse;
import com.healthcare.dtos.AuthRequest;
import com.healthcare.dtos.AuthResp;
import com.healthcare.dtos.UserDTO;
import com.healthcare.entities.UserEntity;

public interface UserService {
//get all users
	List<UserDTO> getAllUsers();

	String addUser(UserEntity user);

	ApiResponse deleteUserDetails(Long userId);

	UserEntity getUserDetails(Long userId);

	ApiResponse updateDetails(Long id, UserEntity user);

	AuthResp authenticate(AuthRequest request);
	ApiResponse encryptPassword();
}
