package com.ums.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ums.custom_exceptions.InvalidInputException;
import com.ums.entities.User;
import com.ums.repository.UserRepository;

@Service // spring bean - B.L
@Transactional // auto tx management
public class UserServiceImpl implements UserService {
	// depcy
	@Autowired
	private UserRepository userRepository;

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

}
