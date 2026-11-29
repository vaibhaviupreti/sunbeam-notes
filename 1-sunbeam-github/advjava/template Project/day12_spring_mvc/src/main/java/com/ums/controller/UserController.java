package com.ums.controller;
import com.ums.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ums.entities.User;
import com.ums.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController {

//    private final UserServiceImpl userServiceImpl;
	
//depcy
	@Autowired //by type : Field Level D.I
	//@Autowired (required = true) (most important)
	//what id container does not find: user services depcy ??? - will spring cont continues? and null ptr exc or  spring aborts [this will happen] because: @Autowired (required = true) //this depcy is mandatory
	//if you want to change value to false, then spring container continues but if depcy injection fails you will get a null pointer exc.
	//others are ctor based, ....based
	//controller will be created first | depcy first | obj first //not recommended 
	
//	to avoid depent first - use cto based DI
	private UserService userService;
//	public UserController(UserServiceImpl userServiceImpl) {
//		System.out.println("in ctor "+getClass());
//		this.userServiceImpl = userServiceImpl;
//	}
	 public UserController(UserService userService) {
	        System.out.println("in ctor " + getClass());
	        this.userService = userService;
	    }
	/*
	 * Path - /users/list
	 * Method - GET
	 * Resp - LVN (List)
	 * 
	 * handler ka cname
	 * servlet mein : incoming url + fully name | those were pre def method | here List users is not pre def (ordinary java c..) | container has to manage | web container was keeping fully qualified c name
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
	
	 // show add user form
    @GetMapping("/add")
    public String showAddUserForm(Model model) {
        model.addAttribute("user", new User());
        return "users/add";
    }
    
    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") User user) {
        userService.addUser(user);
        return "redirect:/users/list";
    }

	
}
