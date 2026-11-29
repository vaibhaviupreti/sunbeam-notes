package com.ums.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ums.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController {
//depcy
	@Autowired //by type : Field Level D.I
	private UserService userService;
	public UserController() {
		System.out.println("in ctor "+getClass());
	}
	/*
	 * Path - /users/list
	 * Method - GET
	 * Resp - LVN (List)
	 */
	@GetMapping("/list")
	public String listUsers(Model map) {
		System.out.println("in list users "+map);//{}
		//inovke service -> dao -> hits DB -> result (list)
		map.addAttribute("user_list", userService.getAllUsers());
		return "users/list";///WEB-INF/views/users/list.jsp
	}
	/*
	 * Handler rets - /users/list (LVN) -> D.S + model attribute map
	 * -> V.R 
	 * -> forwards view layer
	 * 
	 */
	
}
