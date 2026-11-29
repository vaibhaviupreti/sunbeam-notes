import java.util.Scanner;

class Employee // blueprint / template -- logical / Imaginary Entity -- user-defined data-type
{	
	//fields 
	private int empid; // Instance variable 
	private String name; // Instance variable
	private double salary; // Instance variable
	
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
		//emp.salary = 0.0; // private fields are not accessible outside the class  

	}

}
