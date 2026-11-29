package com.ems.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	public HomeController() {
		System.out.println("in ctor " + getClass());
	}
	/*
	 * Path - /ctx_path/
	 * Method - GET
	 * Resp - welcome.jsp
	 */
	@GetMapping("/")
	public String renderWelcomePage()
	{
		System.out.println("in render welcome page ...");
		return "welcome"; //AVN - /WEB-INF/views/welcome.jsp
	}
}
