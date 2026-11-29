package com.ums.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ums.entities.User;

import jakarta.persistence.EntityManager;
@Repository //to declare spring bean - DAL
public class UserDaoImpl implements UserDao {
	@Autowired
	private EntityManager entityManager;

	@Override
	public List<User> getAllUsers() {
		
		return entityManager
				.createQuery("select u from User u", User.class)
				.getResultList();
	}

	@Override
	public String deleteUserDetails(User user) {
		entityManager.remove(user);	
		return "Deleted user details ....";
	}

	@Override
	public User getUserDetails(Long uid) {
		// TODO Auto-generated method stub
		return entityManager.find(User.class, uid);
	}
	
	
	
	

}
