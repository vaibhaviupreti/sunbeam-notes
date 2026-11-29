package com.cdac.dependent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

//singleton & eager , id =public_school
// maths teacher & football coach
@Component("public_school")
public class PublicSchool implements School {
	// Field level D.I

	/*
	 * by name - SC tries to check is there any mathcin bean id with "maths"
	 * matches -> no exc - D.I succeeds.
	 * 
	 */
	@Autowired 
	@Qualifier("maths") //by qualifying bean id
	private Teacher subjectTeacher;

	@Autowired @Qualifier("footballCoach")
	private Coach sportsCoach;

	public PublicSchool() {
		System.out.println("in constructor -" + getClass());
	}

	@Override
	public void manageAcademics() {
		System.out.println("Managing academics here -");
		subjectTeacher.teach();
	}

	@Override
	public void organizeSportsEvent() {
		System.out.println("Preparing fro sports event");

		System.out.println("Coach -> " + sportsCoach.getDailyWorkout());
	}

	// custom init mehtod
	@PostConstruct
	public void myInit() {
		System.out.println("in init of " + getClass());
	}

	// custom destroy mehtod
	@PreDestroy
	public void myDestroy() {
		System.out.println("in destroy of " + getClass());
	}

}
