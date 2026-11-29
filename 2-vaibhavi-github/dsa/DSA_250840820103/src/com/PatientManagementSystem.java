package com;

import java.util.Scanner;


public class PatientManagementSystem {
	public static Scanner sc = new Scanner(System.in);
	static class Patient{
		private int ID;
		private String Name;
		private String Gender;
		private int Age;
		private String Diagnosis; //fever headache cold 
		private double BillingAmount;
		private Patient next;
		private Patient prev;
		
		public Patient() {
			//default constructor
		}
		public Patient(int id,String name,String gender,int age,String diagnosis) {
			ID=id;
			Name=name;
			Gender=gender;
			Age=age;
			Diagnosis=diagnosis;
			BillingAmount=0;			
		}
		
	}//----------------------------end of patient------------------------------------------------------
	private static Patient head = null;
	public PatientManagementSystem() {
		head=null;
	}
	
//	methods for patient list : linked list
	
	public static void addLast(Patient newNode){
		if(head==null)
		{
			head=newNode;
		}
		else {
			Patient trav = head;
			while (trav.next!=null)
			{
				trav=trav.next;
			}
			trav = newNode;
		}		
	}
	
	public static void addLast(Patient newNode,double bill){
		if(head==null)
		{
			head=newNode;
		}
		else {
			Patient trav = head;
			while (trav.next!=null)
			{
				trav=trav.next;
			}
			trav = newNode;
		}		
	}
	
	public static void addFirst(Patient newNode){	
		if(head==null)
		{
			head=newNode;
		}
		if(head.next==null)
		{
//			1 patient is there
			newNode.next=head;
			head = newNode;
		}
		else {
			System.out.println("invalid add first");
		}
		
	}
	
//	Add patient (regular)
	public void addRegularPatient() {
		System.out.println("Enter patient details:");
		System.out.println("Enter patient ID:");
		int id = sc.nextInt();
		System.out.println("Enter patient Name:"); sc.next();
		String name = sc.nextLine();
		System.out.println("Enter patient Gender:"); sc.next();
		String gender = sc.nextLine();
		System.out.println("Enter patient Age:");
		int age = sc.nextInt();
		System.out.println("Enter patient Disease:"); sc.next();
		String diagnosis = sc.nextLine();
		
		Patient p = new Patient(id,name,gender,age,diagnosis);
		addLast(p);
		System.out.println("Patient added !");
	}
	
//	Add patient (critical)
	public void addCriticalPatient() {
		System.out.println("Enter patient details:");
		System.out.println("Enter patient ID:");
		int id = sc.nextInt();
		System.out.println("Enter patient Name:"); sc.next();
		String name = sc.nextLine();
		System.out.println("Enter patient Gender:"); sc.next();
		String gender = sc.nextLine();
		System.out.println("Enter patient Age:");
		int age = sc.nextInt();
		System.out.println("Enter patient Disease:"); sc.next();
		String diagnosis = sc.nextLine();
		
		Patient p = new Patient(id,name,gender,age,diagnosis);
		addFirst(p);
		System.out.println("Patient added on priority !");
	}
	
//	Add critical patient
	
//	Delete patient by ID	
	
	 public static int deleteById()
	 {
		 System.out.println("enter patient ID: ");
		 int id = sc.nextInt();
		 if (head == null) {
	            System.out.println("No patient to delete.");
	            return 0;
	        }
		 if (head.ID == id) {
	            head = head.next;
	            System.out.println("Patient deleted.");
	            return 0;
	        }
		 else {
//			 trav = head;
			 Patient prev = head;
		     Patient temp = head.next;
	
			 while (temp != null && temp.ID != id) {
		            prev = temp;
		            temp = temp.next;
		        }

		        if (temp == null) {
		            System.out.println("Patient ID not found.");
		        } else {
		            prev.next = temp.next;
		            temp.next.prev = prev;
		            System.out.println("Patient deleted.");
		        }
		 }
		 		 
		 return 1;
		 
	 }

//	print pending patients(regular + critical)
	 public static void display() {
	        if (head == null) {
	            System.out.println("patient list is empty.");
	            return;
	        }

	        Patient temp = head;
	        while (temp != null) {
	            System.out.println( temp.ID + "  " + temp.Name + "  " + temp.Age + "  " + temp.Diagnosis);
	            temp = temp.next;
	        }
	    }
	 
//	 display first
	 public static Patient displayFirst() {
	        if (head == null) {
	            System.out.println("pending patient list is empty.");
	            return null;
	        }
	        return head;
	    }
	 
//	serve patient
//	- critical first (on priority) - regardless of arrival order | serve regular ones in FCFS | Bill amount add when you serve a patient
//	order in which patient were served
//	 -------------------------------------------------------------------------------------------
	 public static PatientManagementSystem pending = new PatientManagementSystem();
	 public static PatientManagementSystem served = new PatientManagementSystem();
	 
	 //remove first
	 public static void deleteFirst(){
		 if (head == null) {
	            System.out.println("All are served. None in the pending list");
	            return;
	        }
		 else {
			 Patient served = new Patient(head.ID,head.Name,head.Gender,head.Age,head.Diagnosis);
			 head.next.prev = head;
			 head = head.next;
		 }
		
	 }
	 
	 
//	todays [ total collection ] - bill total.
	
	 public static void countTotal() {
		 double total = 0;
	        if (head == null) {
	            System.out.println("patient list is empty.");
	            return;
	        }

	        Patient temp = head;
	        while (temp != null) {
	            total = temp.BillingAmount;
	            temp = temp.next;
	        }
	    }
	 
	
	public static int menu(){
		//menu
		int choice;
		System.out.println("Select from the following: ");
		System.out.println("1. Add patient.(regular)");
		System.out.println("2. Add critical patient");
		System.out.println("3. Delete Patient by ID");
		System.out.println("4. Print Pending patients(both regular and critical)");
		System.out.println("5. Serve patient");
		System.out.println("6. Print the order in which patients were served");
		System.out.println("7. Print today's total collection.");
		choice = sc.nextInt();
		return choice;
	}
	
	public static void main(String[] args) {
//		2 linked list objects to add served
		
//		pending patients
		
		while(true) {
			int choice = menu();
//			switch code
			switch (choice) {
			case 1: {
//				Add patient.(regular)				
				pending.addRegularPatient();
				break;
			}
			case 2: {
//				Add  patient.(critical)
				pending.addCriticalPatient();
				break;
			}
			
			case 3: {
//				Delete patient.(by ID)
				deleteById();
				break;
			}
			case 4: {
//				Print patient.(pending)
				display(); break;
			}
			case 5: {
//				Serve patient.(rules
				Patient firstServed = displayFirst();
				pending.deleteFirst();
				double bill=100.0;
				served.addLast(firstServed,bill);
				break;
			}
			case 6: {
//				print patient serve order
				served.display(); break;
			}
			case 7: {
				// trav and sum
				break;
			}
			default:
				System.out.println("Invalid choice.. " + choice);
				System.exit(0);
			}
			
		}
	}

}
//------------------------------------------------------------------------------------------------------------
 