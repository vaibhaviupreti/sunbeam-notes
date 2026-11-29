package com.cdac.tester;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cdac.dependent.PublicSchool;

public class TestSpringContainer {

	public static void main(String[] args) {
		try(ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("bean-config.xml")) {			
			System.out.println("SC up & running ....");
			//get spring bean from SC
			PublicSchool school1=ctx.getBean("public_school", PublicSchool.class);
			//invoke B.L - manage acads
			school1.manageAcademics();
			PublicSchool school2=ctx.getBean("public_school", PublicSchool.class);
			System.out.println(school1==school2);//f
			
			
		} //JVM - ctx.close() -> SC shuts down -> checks for destroy -singleton beans - yes -> calles destroy -> GC  -> shut down
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
