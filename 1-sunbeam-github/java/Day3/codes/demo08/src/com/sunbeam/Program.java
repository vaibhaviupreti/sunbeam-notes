package com.sunbeam;
class Employee{
	private int empid; 
	private String name; 
	private double salary; 
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(int empid, String name, double salary) {
		this.empid = empid;
		this.name = name;
		this.salary = salary;
	}
	public void printRecord( ) {
		System.out.printf("Empid : %d Name : %s Salary : %.2f\n",empid,name,salary);
	}
	
}
public class Program {

	public static Employee[] getInstances( ) {
		Employee[] arr = new Employee[3]; 
		arr[0] = new Employee(3, "Rohan", 1000.00); 
		arr[1] = new Employee(2, "Nilesh", 2000.00); 
		arr[2] = new Employee(1, "Pratik", 3000.00); 
		return arr; 
	}
	public static void printRecord(Employee[] arr) {
		for(int i = 0 ; i < arr.length; i++) {
			arr[i].printRecord();
		}
	}
	public static void main5(String[] args) {
		Employee[] arr = Program.getInstances();
		Program.printRecord(arr);
	}
	public static void main(String[] args) {
		Employee emp1 = new Employee(1, "Rohan", 1000.00); 
		Employee emp2 = new Employee(2, "Prashant", 3000.00); 
		Employee emp3 = new Employee(3, "Pratik", 2000.00);
		Employee[] arr = {emp1 , emp2 , emp3}; 
		for(int i = 0 ; i < arr.length ; i++) {
			arr[i].printRecord();
		}
	}
	public static void main4(String[] args) {
		Employee[] arr = new Employee[] {new Employee(), new Employee() , new Employee()}; 
		for(int i = 0 ; i < arr.length ; i++)
			arr[i].printRecord();
	}
	public static void main3(String[] args) {
		Employee[] arr = new Employee[3]; 
		arr[0] = new Employee(3, "Rohan", 1000.00); 
		arr[1] = new Employee(2, "Nilesh", 2000.00); 
		arr[2] = new Employee(1, "Pratik", 3000.00); 
		
		for(Employee e : arr)
			e.printRecord();
	}
	public static void main2(String[] args) {
		Employee[] arr;
		arr = new Employee[3];
		arr[0].printRecord();// java.lang.NullPointerException
		arr[1].printRecord();//java.lang.NullPointerException
		arr[2].printRecord();//java.lang.NullPointerException
	}
	public static void main1(String[] args) {
		Employee[] arr;
		arr = new Employee[3]; 
		System.out.println(arr[0]);// null
		System.out.println(arr[1]);// null
		System.out.println(arr[2]);// null

	}

}






