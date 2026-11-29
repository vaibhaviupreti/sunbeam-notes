package com.cdac.dependent;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

public class PublicSchool implements School {
	private Teacher subjectTeacher;
	private Coach sportsCoach;
	

	public PublicSchool() {
		System.out.println("in ctor of " + getClass());		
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
	public void myInit() {
		System.out.println("in init of " + getClass());
	}
	// custom destroy mehtod
	public void myDestroy() {
		System.out.println("in destroy of " + getClass());
	}	
	//setter Based D.I

	public void setSubjectTeacher(Teacher subjectTeacher) {
		System.out.println("in setter - teacher");
		this.subjectTeacher = subjectTeacher;
	}

	public void setSportsCoach(Coach sportsCoach) {
		System.out.println("in setter - coach");
		this.sportsCoach = sportsCoach;
	}

}
