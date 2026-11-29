package com.student;

public class Student {
	int rollno;
	String name;
	double marks;
	public Student() {}
	public Student(int rollno, String name, double marks) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.marks = marks;
	}
	
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return String.format("Roll: %d, name: %s, marks: %f",rollno,name,marks);
	}
	@Override
//	public boolean equals(Object obj) {
//		if (this == null)
//			return false;
//		if (this == obj)
//			return true;
////		if (obj.ins)
//				
//		Student other = (Student) obj;
//		if(this.rollno==other.rollno)
//			return true;
//		return false;
//	}
	
	public boolean equals(Object obj) {
		System.out.println("this and other: " + this.rollno + ", other... " + obj.toString());
		if(this == null)
			return false; 
		if(this == obj)
			return true; 
		if(!(obj instanceof Student))
			return false; 
		Student other = (Student) obj;
		if(this.rollno == other.rollno)
			return true; 
		return false; 
	}

}
