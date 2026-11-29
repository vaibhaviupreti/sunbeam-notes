package com.healthcare.dao;

import com.healthcare.entities.Doctor;

public interface DoctorDao {
	
	Doctor getDoctorDetailsByDoctorId(Long docId);
	Doctor getDoctorDetailsByDoctorId2(Long docId);
}
