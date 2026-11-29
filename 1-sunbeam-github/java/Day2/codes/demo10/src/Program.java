import java.util.Scanner;

class Employee // blueprint / template -- logical / Imaginary Entity -- user-defined data-type
{
	// fields
	private int empid; // Instance variable
	private String name; // Instance variable
	private double salary; // Instance variable
	
	//this = employee 
	// setter / mutator
	public void setSalary(double salary) {
		this.salary = salary;
	}

	// getter / inspector
	public double getSalary() {
		return salary;
	}
	
	//this = employee 
	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
	
	//this = employee 
	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public int getEmpid() {
		return empid;
	}

}

//Tester class 
class EmployeeTest {
	
	Employee employee = new Employee(); 
	
	public void acceptRecord() { // Instance method
		Scanner sc = new Scanner(System.in);

		System.out.print("Name : ");
		String name = sc.nextLine(); 
		employee.setName(name); // employee.setName(employee , name);

		System.out.print("Empid : ");
		int empid = sc.nextInt();
		employee.setEmpid(empid); // employee.setEmpid(employee , empid);
		
		System.out.print("Salary : ");
		double salary = sc.nextDouble();
		employee.setSalary(salary); // employee.setSalary(employee , salary);
	}

	
	public void printRecord() {// Instance method
		System.out.println("Name : " + employee.getName());
		System.out.println("Empid : " + employee.getEmpid());
		System.out.println("Salary : " + employee.getSalary());
	}
}

public class Program {

	public static void main(String[] args) {
		EmployeeTest employeeTest = new EmployeeTest(); 
		employeeTest.acceptRecord();
		employeeTest.printRecord();
		
	}

}
