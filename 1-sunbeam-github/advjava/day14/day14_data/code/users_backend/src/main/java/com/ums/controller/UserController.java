package com.ums.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ums.entities.User;
import com.ums.service.UserService;

@RestController 
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
	//depcy 
	@Autowired
	private UserService userService;
	/*
	 * 1. Get All Users
URI (path) - /users
Method - GET
Payload - none
Resp - SC 200 + List<User>
	 */
	@GetMapping
	public List<User> renderUserList() {
		System.out.println("in render user list");
		return userService.getAllUsers();
	}

}
