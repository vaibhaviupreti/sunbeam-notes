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

//	contr calls tx method - internals?
//			---------------------------------
//			tx-begins
//			service layer calls dao method
//			dao meth returns 
//			service meth returns
//			now, tx mgr checks for unchecked RT exc. - no exc[commit and session.flush()-dirty check-session.close]/rollback-session.close()
	
	
	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userDao.getAllUsers();
	}

	@Override
	public void addUser(User user) {
		// TODO Auto-generated method stub
		userDao.saveUser(user);
		
	}

}
