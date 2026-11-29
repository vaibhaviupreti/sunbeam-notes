package com.ums.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ums.dao.UserDao;
import com.ums.entities.User;

@Service //to declare spring bean - B.L
@Transactional
public class UserServiceImpl implements UserService {
	//Depcy
	@Autowired
	private UserDao userDao;

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userDao.getAllUsers();
	}

}
