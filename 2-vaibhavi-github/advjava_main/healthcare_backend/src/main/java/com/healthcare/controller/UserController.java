package com.healthcare.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.dtos.ApiResponse;
import com.healthcare.dtos.AuthRequest;
import com.healthcare.dtos.UserDTO;
import com.healthcare.entities.User;
import com.healthcare.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController //= @Controller + @ResponseBody
@RequestMapping("/users")  //base url-pattern
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor //Creates a parameterized ctor having final & non null fields
public class UserController {
	//depcy 	
	private final UserService userService;
	/*
	 * 1. Get All Users (get resource - readonly)
URI (path) - /users
Method - GET
Payload - none
Resp - SC 200 + List<UserDTO> - if list is not empty
user details - user id , name , dob , role , reg amount
 In case of empty list -       SC 204 , no body
	 */
	@GetMapping
	public /* @ResponseBody */  ResponseEntity<?> renderUserList() {
		System.out.println("in render user list");
		List<UserDTO> list = userService.getAllUsers();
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
	/*
	 * URI - /users/{userId}
Method - DELETE
Payload - URI template var - @PathVariable
Success Resp -  SC 200 +ApiResponse (DTO)
 - time stamp , status - success , message - user details deleted

Failure Resp - SC 404 , + ApiResponse (DTO)
 - time stamp , status - failed , message - error mesg - user not found !!!!

	 */
	@DeleteMapping("/{userId}")
	//@PathVariable - Method arg level annotation , to bind incoming URI var
	//to method argument
	public ResponseEntity<?> deleteUserDetails(@PathVariable Long userId) {
		System.out.println("in delete "+userId);
		try {
			//invoke service layer method
			return ResponseEntity.ok(userService.deleteUserDetails(userId));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND) //SC 404
					.body(new ApiResponse("Failed", e.getMessage()));
		}
	}
	/*
	 * Get existing user details By Id(from the back end) : GET
URI - /users/{userId}
Method - GET
Success Resp -  SC 200 + User details

Failure Resp - SC 404  + ApiResponse (DTO)
 - time stamp , status - failed , message - error mesg - user not found !!!!
Hint - Use findById

	 */
	@GetMapping("/{userId}")
	public ResponseEntity<?> getUserDetails(@PathVariable Long userId) {
		System.out.println("in get user details "+userId);
		try {
			return ResponseEntity.ok(
					userService.getUserDetails(userId));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND) //SC 404
					.body(new ApiResponse("Failed", e.getMessage()));
		}
	}
	/*
	 * Desc -Complete Update user details
	 * URI - /users/{id}
	 * Payload - request body - user details to be updated
	 * Success - SC 200 + ApiResp 
	 * Failed - SC 400
	 */
	@PutMapping("/{id}")
	//swagger annotation - use till testing phase
	@Operation(description ="Complete Update user details")
	public ResponseEntity<?> updateUserDetails(@PathVariable Long id,@RequestBody User user) {
		System.out.println("in update "+id+" "+user);
		try {
			return ResponseEntity.ok(userService.updateDetails(id,user)
					);
		} catch (RuntimeException e) {
			System.out.println(e);
			return ResponseEntity.badRequest().build();
		}
	}
	/*
	 * 2. Patient Login / Doctor Login(User Login)  common

URL - http://host:port/users/signin
Method - POST  (for security , JWT generation, JSON payload)
Eg . Patient Logs in 
Payload - email , password  
Success Resp -Sc 200 |201  Auth Resp (user id ,name, email , role , message)
Failure Resp - SC 401 ApiResp DTO(status :  failure , timestamp , message)

	 */
	@PostMapping("/signin")
	@Operation(description = "User Login")
	public ResponseEntity<?> userSignIn(@RequestBody AuthRequest request) {
		System.out.println("in user sign in "+request);
		try {
			return ResponseEntity.ok(
					userService.authenticate(request));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)//SC 401
					.body(new ApiResponse("Failed", e.getMessage()));
		}
	}

}
