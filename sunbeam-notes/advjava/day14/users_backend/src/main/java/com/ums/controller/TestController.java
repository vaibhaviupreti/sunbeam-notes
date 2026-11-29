package com.ums.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController /*
				 * To declare a spring bean with P.L , to generate result
				 * 
				 * @Controller - class level + @ResponseBody - implicitly added on ret type of
				 * all request handling methods (@GetMapping | @PostMapping.....)
				 */
@RequestMapping("/test")
public class TestController {
	public TestController() {
		System.out.println("in ctor " + getClass());
	}
	/*
	 * Path - /test
	 * Method - GET
	 * Payload - none
	 * Resp - List<Integer> -> Json[] -> REST clnt
	 */
	@GetMapping
	public List<Integer> testEndPoint() {
		System.out.println("in test ");
		return List.of(10, 20, 30, 40);
	}
}
