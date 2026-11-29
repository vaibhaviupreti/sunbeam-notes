package com.ums.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ums.custom_exceptions.InvalidInputException;
import com.ums.custom_exceptions.ResourceNotFoundException;
import com.ums.dtos.ApiResponse;
import com.ums.entities.User;
import com.ums.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service // spring bean - B.L
@Transactional // auto tx management
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	// depcy - Constructor based D.I
	
	private final UserRepository userRepository;

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	@Override
	public String addUser(User user) {
		// 1. validate for dup email or phone no
		if (userRepository.existsByEmailOrPhone(user.getEmail(), user.getPhone())) {
			//dup email or phone no -> throw custom unchecked exception
			throw new InvalidInputException("Dup email or phone !!!!!!!!");
		}
		//2. save user details
		User persistentUser = userRepository.save(user);		
		return "New User added with ID="+persistentUser.getId();
	}//tx.commit() -> session.flush() -> DML - insert -> session.close()

	@Override
	public ApiResponse deleteUserDetails(Long userId) {
		//1. check if user exists by id
		if(userRepository.existsById(userId)) {
			//=> user exists -> mark it for removal
			userRepository.deleteById(userId);
			return new ApiResponse("Success", "User details deleted ....");
		}
		//user doesn't exist
		throw new ResourceNotFoundException("User doesn't exist by id !!!!!");
	}//deletes rec from DB

	@Override
	public User getUserDetails(Long userId) {
		// TODO Auto-generated method stub
		return userRepository.findById(userId) //Optional<User>
				.orElseThrow(() -> new ResourceNotFoundException("Invalid user id !!!!!"));
	}

	@Override
	public ApiResponse updateDetails(Long id, User user) {
		// 1. get user details by id
		User persistentUser=getUserDetails(id);
		//2 . call setters
		persistentUser.setDob(user.getDob());
		persistentUser.setFirstName(user.getFirstName());
		persistentUser.setLastName(user.getLastName());
		persistentUser.setPassword(user.getPassword());
		persistentUser.setRegAmount(user.getRegAmount());
		//similarly call other setters		
		return new ApiResponse("Success", "Updated user details");
	}
	
	
	
	

}
