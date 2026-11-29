package com.cdac.tester;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cdac.dependent.PublicSchool;

public class TestSpringContainer {

	public static void main(String[] args) {
		//Represents SC - booted from xml based instructions - <resources>
		try(ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("bean-config.xml")) {			
			System.out.println("SC up & running ....");
			//get spring bean from SC
			PublicSchool school1=ctx.getBean("public_school", PublicSchool.class);//sc bean -> pub-sc 1 -> init
			System.out.println("School funds "+school1.getFunds());
			//invoke B.L - manage acads (teacher)
			school1.manageAcademics();
			// invoke B.L - organize sports event (coach)
			school1.organizeSportsEvent();
			PublicSchool school2=ctx.getBean("public_school", PublicSchool.class);// pub-sc 2 -> init
			System.out.println(school1==school2);//t
			
			
		} //JVM - ctx.close() -> SC shuts down -> checks for destroy -singleton beans - yes -> calles destroy -> GC  -> shut down
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
