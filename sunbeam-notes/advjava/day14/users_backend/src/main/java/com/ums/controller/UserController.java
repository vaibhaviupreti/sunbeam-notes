package com.ums.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ums.entities.User;
import com.ums.service.UserService;

@RestController //= @Controller + @ResponseBody
@RequestMapping("/users")  //base url-pattern
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
	//depcy 
	@Autowired
	private UserService userService;
	/*
	 * 1. Get All Users (get resource - readonly)
URI (path) - /users
Method - GET
Payload - none
Resp - SC 200 + List<User> - if list is not empty
 In case of empty list -       SC 204 , no body
	 */
	@GetMapping
	public /* @ResponseBody */  ResponseEntity<?> renderUserList() {
		System.out.println("in render user list");
		List<User> list = userService.getAllUsers();
		if(list.isEmpty())
			return ResponseEntity.status(HttpStatus.NO_CONTENT)
					.build(); //only status code : 204
		//=> non empty body
		return ResponseEntity.ok(list); //SC 200 + List -> Json[]
	}
	/*
	 * Handler (RestController) -> rets @ResponseBody List<User> 
	 * -> D.S
	 * -> Spring boot chooses default vendor for HttpMessageConverter
	 *  -> jackson perform serialization java-> json -> sent to REST client
	 *  
	 */
	/*
	 * Add new User
URI - /users
Method - POST
Payload - JSON representation of User details -> User : 
@RequestBody - imported from spring
Success Resp - SC 201 + success message
Failed Resp - Due to dup email - SC 409 (conflict) + error mesg (email already exists !!!!!)
	 */
	@PostMapping
	public ResponseEntity<?> addNewUser(@RequestBody User user) {
		System.out.println("in add user "+user);
		//1. invoke service -> validate if email exists ->
//yes -> throw custom exc : un checked  (mesg)  -> SC 409 (conflict) + error mesg
		//chk for dup phone no : optional check !!!!
		//=> valid data -> save details -> SC 201 + success mesg
		try {
		//call service layer method
			return ResponseEntity.status(HttpStatus.CREATED)//SC 201
					.body(userService.addUser(user));
		} catch (RuntimeException e) {
			System.out.println(e);
			return ResponseEntity.status(HttpStatus.CONFLICT) //SC 409
					.body(e.getMessage());
		}
	}

}
