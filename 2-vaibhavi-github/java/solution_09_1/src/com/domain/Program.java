package com.domain;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Scanner;

import com.student.Student;
import com.utils.SortOnMarks;
import com.utils.SortOnName;

public class Program {
	private static Scanner sc = new Scanner(System.in);
	
	private static List<Student> studentList = new ArrayList<>(); //list initially empty
	
	public static int menulist() {
		System.out.println("1. Add Students");
		System.out.println("2. Display Students");
		System.out.println("3. Search/Find Students(on Rollno)");
//		-----------------------sort-------------------------------
		System.out.println("4. Sort Students(on Name)");
		System.out.println("5. Sort Students(on Marks)");
		System.out.println("0. Exit");
		return sc.nextInt();
	}
	
	public static void acceptValuesFromUser(){
		System.out.println("Enter Student roll: ");
		int roll = sc.nextInt();
		
		System.out.println("Enter Student name: ");
		 //accept keyboard enter
		sc.nextLine();
		String name = sc.nextLine();
		
		
		System.out.println("Enter Student marks: ");
		double marks = sc.nextDouble(); 
		
		studentList.add(new Student(roll, name, marks));
		System.out.println("Details Added...");
	}
	
	public static void displayStudents() {
		for(Student student:studentList) {
			System.out.println(student.toString());
		}
	}
	
	public static void getRollNum(){
		System.out.println("Enter roll you want to search: ");	
	}
	
	public static Student findStudentwithRoll(int roll) {
//		sRoll[0] = sc.nextInt();
		System.out.println("find by roll - "+ roll);
		Student newS = new Student(); //object
		newS.setRollno(roll); //only roll set
		System.out.println("newS roll.." + newS.getRollno());
;		//now find - compare
		for(Student s : studentList) {
			if(s.equals(newS)) {
				System.out.println("found & returned..");
				return newS;
				}
		}
		return null;
	}
	
	public static void displayStudentDetail(Student s) {
		System.out.println("hello");
		System.out.println(s.toString());		
	}
	
	public static void main(String[] args) {
		int choice;
		int [] sRoll = new int[1];
		Comparator<Student> comparator = null; 
		
		while ((choice = menulist())!=0) {
			switch (choice) {
			case 1: {
				acceptValuesFromUser();							
				break;
			}
			case 2: {
				displayStudents();							
				break;
			}
			case 3: {
				//get roll from user
				System.out.println("Enter roll: ");
				int roll = sc.nextInt();
				//send that to find()
				Student s = findStudentwithRoll(roll);
				//send object value to display
				if(s!=null) {
					displayStudentDetail(s);
				}else System.out.println("s returned null");
				
				break;
			}
			case 4: {
				//sort on name
				System.out.println("sorting...");
				comparator = new SortOnName();
				studentList.sort(comparator);
				Program.displayStudents();
				break;
			}
			case 5: {
				//sort on marks
				System.out.println("sorted on marks: ");
				comparator = new SortOnMarks();	
				studentList.sort(comparator);
				Program.displayStudents();
				break;
			}
			default:
				System.out.println("Your choice: " + choice + ". This is not a valid choice.");
//				break;
			}
			
		}
		
	}
}
