package com.healthcare.dao;

import static com.healthcare.utils.HibernateUtils.getSessionFactory;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.healthcare.dtos.AppointmentRespDTO;
import com.healthcare.entities.Appointment;
import com.healthcare.entities.Doctor;
import com.healthcare.entities.Patient;
import com.healthcare.entities.Status;

public class AppointmentDaoImpl implements AppointmentDao {

	@Override
	public String bookAppointment(Long docId, Long patientId, LocalDateTime ts) {
		String mesg = "Booking failed !!!!!!!!!!";
		// 1. Get Session from SessionFactory
		Session session = getSessionFactory().getCurrentSession();
		// 2. Begin Tx
		Transaction tx = session.beginTransaction();// tx - 1
		try {
			// 3. Get doc details by its id
			Doctor doctor = session.find(Doctor.class, docId);
			// 3.5 chk doc 's availability - later
			// 4. Get Patient details by id
			Patient patient = session.find(Patient.class, patientId);
			if (doctor != null && patient != null && isDoctorAvailable(docId, ts)) {

				// 5. Create Appointment object(transient) , set TS , status : SCHEDULED
				Appointment appointment = new Appointment();
				appointment.setAppointmentDateTime(ts);
				appointment.setStatus(Status.SCHEDULED);
				// 6 Establish uni dir asso (Apppointment ---> Doc )
				appointment.setMyDoctor(doctor);
				// & Apppointment ---> Patient)
				appointment.setMyPatient(patient);
				// 7 save
				session.persist(appointment);
				mesg = "Booked appointment with ID " + appointment.getId();
			}

			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null)
				tx.rollback();
			// inform caller - by re throwing the same exception
			throw e;
		}
		return mesg;
	}

	// add private method to chekc doc's availability
	private boolean isDoctorAvailable(Long docId, LocalDateTime ts) {
		String jpql = """
				select a.id from Appointment a
				    where a.myDoctor.id=:did and
				      a.status = :sts and
				      a.appointmentDateTime >= :start and
				a.appointmentDateTime  < :end
				""";
		List<Long> ids = null;
		LocalDateTime start = ts.minusMinutes(30);
		LocalDateTime end = ts.plusMinutes(30);
		// 1. Get Session from SessionFactory - same session
		Session session = getSessionFactory().getCurrentSession();

		ids = session.createQuery(jpql, Long.class)
				.setParameter("did", docId)
				.setParameter("sts", Status.SCHEDULED)
				.setParameter("start", start)
				.setParameter("end", end)
				.getResultList();

		return ids.isEmpty();
	}

	@Override
	public List<AppointmentRespDTO> getPatientUpcomingAppointments(Long patientId) {
		List<AppointmentRespDTO> dtos=null;
		String jpql="""
				select new com.healthcare.dtos.AppointmentRespDTO
				(a.id,a.appointmentDateTime,a.myDoctor.userDetails.firstName
				,a.myDoctor.userDetails.lastName)
				from Appointment a 
				where a.myPatient.id=:pid and
				a.status=:sts 
				order by a.appointmentDateTime asc				
				""";
		//1. Get Session from SessionFactory
		Session session=getSessionFactory().getCurrentSession();
		//2. Begin Tx
		Transaction tx=session.beginTransaction();
		try {
			dtos=session.createQuery(jpql, AppointmentRespDTO.class)
					.setParameter("pid", patientId)
					.setParameter("sts", Status.SCHEDULED)
					.getResultList();
			tx.commit();
		} catch (RuntimeException e) {
			if(tx != null)
				tx.rollback();
			//inform caller - by re throwing the same exception
			throw e;
		}
		return dtos;
	}
	
	

}
