package com.healthcare.entities;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//JPA annotations
@Entity
//add unique constraint on - doctor_id , appointment_date_time
@Table(name = "appointments",
uniqueConstraints = @UniqueConstraint(columnNames = {"appointment_date_time","doctor_id"}))
@AttributeOverride(name = "id", column = @Column(name = "appointment_id"))
//Lombok annotations
@NoArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class Appointment extends BaseEntity {
	@Column(name="appointment_date_time")
	private LocalDateTime appointmentDateTime;
	@Enumerated(EnumType.STRING)
	private Status status;
	// Appointment(s) *----->1 Doctor
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="doctor_id",nullable = false)
	private Doctor myDoctor;
	// Appointment(s) *----->1 Patient
	@ManyToOne (fetch = FetchType.LAZY)
	@JoinColumn(name="patient_id",nullable = false)
	private Patient myPatient;
	/*
	 * Patient(s) HAS-A DiagTest(s)
        Patient m---->m DiagTest
	 */
	 @ManyToMany
	    @JoinTable(
	        name = "appointment_diag_tests",
	        joinColumns = @JoinColumn(name = "appointment_id"),
	        inverseJoinColumns = @JoinColumn(name = "test_id")
	    )
	    private Set<DiagTest> diagTests = new HashSet<>();
}
