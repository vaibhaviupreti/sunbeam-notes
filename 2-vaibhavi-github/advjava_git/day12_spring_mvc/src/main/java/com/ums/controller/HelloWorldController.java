package com.ums.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller // to declare spring bean containing - P.L
//singleton & eager
public class HelloWorldController {
	public HelloWorldController() {
		System.out.println("in ctor of " + getClass());
	}
	/*
	 * Request 
	 * URL - http://host:port/ctx_path/
	 * Resp - render welcome page (name)
	 * Key - /
	 * Value - com.ums.controller.HelloWorldController.renderHomePage
	 * 
	 */
	@RequestMapping("/") //@GetMapping 
	public String renderHomePage() {
		System.out.println("in render home page");
		return "index";//Actual view Name - /WEB-INF/views/index.jsp
	}
}
