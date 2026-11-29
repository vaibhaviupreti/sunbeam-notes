package com.cdac.dependent;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

public class PublicSchool implements School {
	private Teacher[] subjectTeachers;
	private Coach[] sportsCoaches;

	// constr based D.I
	public PublicSchool(Teacher[] subjectTeachers, Coach[] sportsCoaches) {
		System.out.println("in constructor -" + getClass());
		this.subjectTeachers = subjectTeachers;
		this.sportsCoaches = sportsCoaches;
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
	public void myInit() {
		System.out.println("in init of " + getClass());
	}

	// custom destroy mehtod
	public void myDestroy() {
		System.out.println("in destroy of " + getClass());
	}

}
