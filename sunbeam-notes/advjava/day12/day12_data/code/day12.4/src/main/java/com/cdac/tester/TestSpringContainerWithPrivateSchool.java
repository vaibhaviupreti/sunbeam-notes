package com.cdac.tester;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cdac.dependent.PrivateSchool;

public class TestSpringContainerWithPrivateSchool {

	public static void main(String[] args) {
		//Represents SC - booted from xml based instructions - <resources>
		try(ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("bean-config.xml")) {			
			System.out.println("SC up & running ....");
			//get spring bean from SC
			PrivateSchool school1=ctx.getBean("private_school", PrivateSchool.class);//sc bean -> pub-sc 1 -> init
			
			//invoke B.L - manage acads (teacher)
			school1.manageAcademics();
			// invoke B.L - organize sports event (coach)
			school1.organizeSportsEvent();
			PrivateSchool school2=ctx.getBean("private_school", PrivateSchool.class);// pub-sc 2 -> init
			System.out.println(school1==school2);//t
			
			
		} //JVM - ctx.close() -> SC shuts down -> checks for destroy -singleton beans - yes -> calles destroy -> GC  -> shut down
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
