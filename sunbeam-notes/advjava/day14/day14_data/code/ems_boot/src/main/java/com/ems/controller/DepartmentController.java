package com.ems.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ems.entities.Department;
import com.ems.service.DepartmentService;

@Controller
@RequestMapping("/departments")
public class DepartmentController {
//depcy
	@Autowired //by type : field level D.I
	private DepartmentService departmentService;
	
	public DepartmentController() {
		System.out.println("in ctor of "+getClass());
	}
	/*
	 * URL - http://localhost:8080/ems/departments/list
       Method - GET
		Resp -render  list of departments , with LVN
	 */
	@GetMapping("/list")
	public String listAllDepartments(Model map) {
		System.out.println("in list all depts "+map);//{}
		map.addAttribute("dept_list", departmentService.getAllDepartments());
		return "departments/list"; //AVN - /WEB-INF/views/departments/list.jsp
	}
	/*
	 * URL - http://localhost:8080/ems/departments/update?deptId=....
       Method - GET
		Resp -render  selected dept details  , with LVN
	 */
	@GetMapping("/update")
	public String getDepartmentDetails(@RequestParam Long deptId, 
			Model map) {
		System.out.println("in get dept details "+map+" "+deptId);//{}
		map.addAttribute("dept_details", departmentService.getDepartmentDetails(deptId));//binding model -> view 
		return "departments/edit"; //AVN - /WEB-INF/views/departments/edit.jsp
	}
	/*
	 * URL - http://localhost:8080/ems/departments/update?deptId=....
       Method - POST
		Resp - After updating , redirect the client to dept list page (via Dept controller)
	 */
	@PostMapping("/update")
	public String updateDepartmentDetails(@RequestParam Long deptId,@ModelAttribute("dept_details") Department dept,RedirectAttributes flashMap)
	{
		System.out.println("in update "+deptId+" "+dept+" "+flashMap);
		flashMap.addFlashAttribute("status", departmentService.updateDetails(deptId,dept));
		return "redirect:/departments/list";
		/*
		 * D.S 
		 * response.sendRedirect(response.encodeRedirectURL("departments/list"));
		 * -> temp redirect resp is sent to the clnt
		 * -> web browswer send a redirect request -> D.S -> H.M -> Dept controller
		 */
	}
}
