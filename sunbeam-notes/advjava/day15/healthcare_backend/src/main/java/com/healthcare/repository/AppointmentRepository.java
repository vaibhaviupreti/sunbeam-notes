package com.healthcare.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.healthcare.dtos.AppointmentResp;
import com.healthcare.entities.Appointment;
import com.healthcare.entities.Status;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
//check for doc's availability
	boolean existsByMyDoctorIdAndAppointmentDateTimeGreaterThanEqualAndAppointmentDateTimeLessThanEqualAndStatus
	(Long docId, LocalDateTime start,LocalDateTime end,Status sts);
	//list patient's upcoming appointments
//	List<Appointment> findByMyPatientIdAndStatusAndAppointmentDateTimeAfter(Long patientId,Status status,LocalDateTime dateTime);
	//Hint JPQL ctor expression
	@Query("select new com.healthcare.dtos.AppointmentResp(a.id,a.myDoctor.userDetails.firstName,a.myDoctor.userDetails.lastName,a.appointmentDateTime,a.status) from Appointment a where a.myPatient.id=:pid and a.appointmentDateTime > :dt and a.status=:sts order by a.appointmentDateTime desc")
	List<AppointmentResp> getAllPatientsUpcomingAppointments(@Param("pid") Long patientId, @Param("dt")LocalDateTime now,@Param("sts") Status sts);
}
