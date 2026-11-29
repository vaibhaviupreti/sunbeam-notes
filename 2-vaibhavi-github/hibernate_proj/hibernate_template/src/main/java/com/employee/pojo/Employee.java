package com.employee.pojo;

import java.time.LocalDate;
import java.util.Arrays;

import jakarta.persistence.*;

@Entity
@Table(name="employee")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long employeeId;
	
	@Column(name = "ename", length=50)
	private String name;
	
	@Column(name="esalary")
	private int salary;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "employementType")
	private EmployementType employementType;
	
	@Column(name = "birthDate")
	private LocalDate dob;
	
	@Column(name = "dept",length = 30)
	private String department;
	
	@Lob
	private byte[] image;
	
//	public Employee(Long employeeId,String name,int salary,EmployementType employementType,LocalDate dob,String department,byte[] image) {
//		super();
//		this.employeeId = employeeId;
//		this.name = name;
//		this.salary = salary;
//		this.employementType = employementType;
//		this.dob = dob;
//		this.department = department;
//		this.image = image;
//	}

	public Employee() {
		//
	}
	public Employee(String name, int salary, EmployementType employementType, LocalDate dob, String department) {
		// TODO Auto-generated constructor stub
		super();
		this.employeeId = employeeId;
		this.name = name; //1
		this.salary = salary; //2
		this.employementType = employementType; //3
		this.dob = dob; //4
		this.department = department; //5
		this.image = image;
	}
//	null AnilKumar 50000 full_time 2000-10-12
	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public EmployementType getEmployementType() {
		return employementType;
	}

	public void setEmployementType(EmployementType employementType) {
		this.employementType = employementType;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}
	
	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", name=" + name + ", salary=" + salary + ", employementType="
				+ employementType + ", dob=" + dob + ", department=" + department + "]";
	}
}


//employee id : Long (auto increment)
//name : string (unique) : varchar(50)
//salary : int
//employment type : enum (FULL_TIME , PART_TIME, CONTRACT)
//birth date : LocalDate
//department : String (varchar 50)
//image : byte[] : blob