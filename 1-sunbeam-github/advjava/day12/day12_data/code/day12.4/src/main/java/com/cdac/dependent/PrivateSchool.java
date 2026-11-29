package com.cdac.dependent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

//singleton & eager , id =private_school
// all teachers & all coaches
//@Component("private_school")
public class PrivateSchool implements School {
	//Field level D.I
	
		/* by data Type 
		 * - SC tries to check is there any bean of type Teacher ?
		 * - 3 matches -> no exc
		 * - D.I succeeds.
		 * 
		 */
	@Autowired  //matches by data type
	private Teacher[] subjectTeachers;
	
	@Autowired
	private Coach[] sportsCoaches;

	
	public PrivateSchool() {
		System.out.println("in constructor -" + getClass());	
	}

	@Override
	public void manageAcademics() {
		System.out.println("Managing academics here -");
		for (Teacher teacher : subjectTeachers)
			teacher.teach();
	}

	@Override
	public void organizeSportsEvent() {
		System.out.println("Preparing fro sports event");
		for (Coach coach : sportsCoaches)
		System.out.println("Coach -> " + coach.getDailyWorkout());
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
