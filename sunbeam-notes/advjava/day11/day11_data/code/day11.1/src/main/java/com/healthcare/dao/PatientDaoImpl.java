package com.healthcare.dao;

import static com.healthcare.utils.HibernateUtils.getSessionFactory;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.healthcare.entities.Patient;
public class PatientDaoImpl implements PatientDao {

	@Override
	public String registerNewPatient(Patient patient) {
		String mesg="Patient reg failed!!!!!";
		//1. Get Session from SessionFactory
		Session session=getSessionFactory().getCurrentSession();
		//2. Begin Tx
		Transaction tx=session.beginTransaction();
		try {
			//first explicitly save user details before cascading
			//After cascade=ALL - no longer needed !
			//session.persist(patient.getUserDetails());//inserts a rec in users table
			session.persist(patient);//using user_id as FK , inserts a rec in patients table
			tx.commit();
			mesg="Patient registered....";
		} catch (RuntimeException e) {
			if(tx != null)
				tx.rollback();
			//inform caller - by re throwing the same exception
			throw e;
		}
		return mesg;
	}

	@Override
	public Patient getPatientSpecificDetails(Long userId) {
		String jpql="select p from Patient p where p.userDetails.id=:uid";
		Patient patient=null;
		//1. Get Session from SessionFactory
		Session session=getSessionFactory().getCurrentSession();
		//2. Begin Tx
		Transaction tx=session.beginTransaction();
		try {
			patient=session.createQuery(jpql, Patient.class)
					.setParameter("uid",userId)
					.getSingleResult();
			//patient - persistent
			tx.commit();
		} catch (RuntimeException e) {
			if(tx != null)
				tx.rollback();
			//inform caller - by re throwing the same exception
			throw e;
		}
		return patient;//DETACHED
	}
	

}
