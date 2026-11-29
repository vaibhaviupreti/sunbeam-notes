package com.ums.controller;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller // to declare spring bean - P.L - mandatory
//to add common base url pattern - 
@RequestMapping("/test") // optional annotation at the class level
//singleton & eager spring bean
public class TestController {
	public TestController() {
		System.out.println("in ctor " + getClass());
	}

	/*
	 * Path - /test/test1 Method - GET Resp - server side Time stamp + LVN Map Key -
	 * /test/test1 (url -pattern) Value - TestController.testModelAndView
	 */
	@GetMapping("/test1")
	public ModelAndView testModelAndView() {
		System.out.println("in test model and view ");
		return new ModelAndView("display/page1", "server_ts", LocalDateTime.now());
	}

	/*
	 * Handler rets ModelAndView -> D.S D.S -> sends LVN -> V.R V.R -> AVN -
	 * /WEB-INF/views/display/page1.jsp -> D.S D.S adds the model attribute under
	 * request scope -> forwards to view layer.
	 * 
	 * 
	 */
	/*
	 * Path - /test/test2 Method - GET 
	 * Resp - server side Time stamp , List<Integer>
	 * + LVN Handler Map Key - /test/test2 (url -pattern) Value -
	 * TestController.testModelMap
	 */
	@GetMapping("/test2")
	public String testModelMap(Model modelMap) {
		System.out.println("in test model map " + modelMap);// {}
		// add model attributes under model map
		modelMap
		.addAttribute("server_time", LocalTime.now())
		.addAttribute("number_list", List.of(10, 20, 30));
		System.out.println("in test model map " + modelMap);//{......}
		return "display/page2";
	}
	/*
	 * Handler method explicitly LVN -> D.S
	 * SC implicitly Model Map -> D.S
	 * D.S -> LVN -> V.R -> AVN  (/WEB-INF/views/display/page2.jsp) -> D.S
	 * D.S adds model attrs (from Model map) -> request scope
	 * fowards to JSP
	 * 
	 */
}
