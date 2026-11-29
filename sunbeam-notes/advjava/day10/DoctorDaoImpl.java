package com.healthcare.dao;

import static com.healthcare.utils.HibernateUtils.getSessionFactory;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.healthcare.entities.Doctor;

public class DoctorDaoImpl implements DoctorDao {

	@Override
	public Doctor getDoctorDetailsByDoctorId(Long docId) {
		Doctor doctor=null;
		//1. Get Session from SessionFactory
		Session session=getSessionFactory().getCurrentSession();
		//2. Begin Tx
		Transaction tx=session.beginTransaction();
		try {
			
			tx.commit();
		} catch (RuntimeException e) {
			if(tx != null)
				tx.rollback();
			//inform caller - by re throwing the same exception
			throw e;
		}
		return doctor;
	}
	
	@Override
	public Doctor getDoctorDetailsByDoctorId2(Long docId) {
		Doctor doctor=null;
		//1. Get Session from SessionFactory
		Session session=getSessionFactory().getCurrentSession();
		//2. Begin Tx
		Transaction tx=session.beginTransaction();
		try {
			
			tx.commit();
		} catch (RuntimeException e) {
			if(tx != null)
				tx.rollback();
			//inform caller - by re throwing the same exception
			throw e;
		}
		return doctor;
	}

}
