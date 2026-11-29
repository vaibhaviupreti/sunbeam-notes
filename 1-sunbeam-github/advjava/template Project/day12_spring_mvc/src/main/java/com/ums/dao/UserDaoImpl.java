package com.ums.dao;
import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ums.entities.User;

@Repository //to declare spring bean - DAL
public class UserDaoImpl implements UserDao {
	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<User> getAllUsers() {		
		return sessionFactory
				.getCurrentSession()
				.createQuery("select u from User u", User.class)
				.getResultList();
	}

	@Override
	public void saveUser(User user) {
		// TODO Auto-generated method stub
		 sessionFactory
         .getCurrentSession()
         .persist(user);
	}

}
