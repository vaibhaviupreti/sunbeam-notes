package com.ums.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ums.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/users")
public class UserController {
//depcy
	@Autowired//(required = true) //by type : Field Level D.I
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
	/*
	 * Path - /users/delete?uid=....
	 * Method - GET
	 * Query string - uid
	 * Resp - after deleting user details , REDIRECT the user back user list page
	 */
	@GetMapping("/delete")
	public String deleteUserDetails(@RequestParam Long uid,
			RedirectAttributes flashMap) {
		System.out.println("in delete "+uid +" "+flashMap);
		//invoke service layer method
		String message = userService.deleteUserDetails(uid);
		//add message : under session scope
		System.out.println(message);
		flashMap.addFlashAttribute("status", message);
		return "redirect:/users/list";
	}
	
}
