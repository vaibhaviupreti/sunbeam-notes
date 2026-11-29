package com.cdac.dependent;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

public class PublicSchool implements School {
	private Teacher subjectTeacher;// =new EnglishTeacher();
	private Coach sportsCoach;
	// funds :long
	private long funds;

	private PublicSchool(Teacher subjectTeacher, long funds1) {
		System.out.println("in ctor of " + getClass());
		this.subjectTeacher = subjectTeacher;
		this.funds = funds1;
	}

	@Override
	public void manageAcademics() {
		System.out.println("Managing academics here -");
		subjectTeacher.teach();
	}

	// custom init mehtod
	public void myInit() {
		System.out.println("in init of " + getClass());
	}

	// custom destroy mehtod
	public void myDestroy() {
		System.out.println("in destroy of " + getClass());
	}

	@Override
	public void organizeSportsEvent() {
		System.out.println("Preparing fro sports event");
		System.out.println("Coach -> " + sportsCoach.getDailyWorkout());
	}

	// get funds -
	public long getFunds() {
		return funds;
	}

	// add factort method
	public static PublicSchool myFactoryMethod(long funds, Teacher myTeacher, Coach myCoach) {
		System.out.println("in factory method");
		PublicSchool school=new PublicSchool(myTeacher, funds);//prog
		school.sportsCoach=myCoach;//prog -> partial IoC
		return school;		
	}

}
