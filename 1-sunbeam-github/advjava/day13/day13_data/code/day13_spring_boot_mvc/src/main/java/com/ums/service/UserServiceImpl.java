package com.ums.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ums.dao.UserDao;
import com.ums.entities.User;

@Service // to declare spring bean - B.L
@Transactional
public class UserServiceImpl implements UserService {
	// Depcy
	@Autowired
	private UserDao userDao;

//Tx mgr - begin Tx -> service -> dao's method -> dao's method rets -> service method rets -> Tx mgr checks for RuntimeException -> no -> tx.commit() -> session.flush(), session.close() 
	// in case of RuntimeException - tx.rollback() -> session.close()
	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userDao.getAllUsers();
	}// rets - List of DETACHED users

	@Override
	public String deleteUserDetails(Long uid) {
		String mesg = "Deleting user details failed";
		// call dao's method
		User user = userDao.getUserDetails(uid);
		if (user != null) {
			//user - PERSISTENT
			mesg = userDao.deleteUserDetails(user);
			//user - REMOVED
		}
		return mesg;
	}//no exc -> tx.commit -> session.flush -> DML - delete -> session.close
	//user - TRANSIENT -> GC

}
