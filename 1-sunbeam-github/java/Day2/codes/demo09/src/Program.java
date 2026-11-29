import java.util.Scanner;

class Employee // blueprint / template -- logical / Imaginary Entity -- user-defined data-type
{	
	//fields 
	private int empid; // Instance variable 
	private String name; // Instance variable
	private double salary; // Instance variable
	
	//setter / mutator 
	public void setSalary(double salary) {
		this.salary = salary;
	}
	//getter / inspector 
	public double getSalary() {
		return salary;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public int getEmpid() {
		return empid;
	}
	
	//methods 
	// this = emp; 
	public void acceptRecord( ) {  // Instance method 
		Scanner sc = new Scanner(System.in); 
		
		System.out.print("Name : ");
		this.name = sc.nextLine(); 
		
		System.out.print("Empid : ");
		this.empid = sc.nextInt(); 
		
		System.out.print("Salary : ");
		this.salary = sc.nextDouble(); 
		
		
	}
	// this = emp
	//method 
	//facilitator 
	public void printRecord( ) {// Instance method
		System.out.println("Name : "+this.name);
		System.out.println("Empid : "+this.empid);
		System.out.println("Salary : "+this.salary);
	}
}

public class Program {

	public static void main(String[] args) {
		Employee emp = new Employee(); 
		emp.acceptRecord(); // emp.acceptRecord(emp);  
		emp.printRecord(); // emp.printRecord(emp);
		emp.setSalary(10000.00); 
		double sal = emp.getSalary(); 
		System.out.println("Updated salary : "+sal);
	}

}
