package com.sunbeam;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;

class Account implements Comparable<Account> {
	private int accountNumber; 
	private String accountType; 
	private double accountBalance; 
	public Account() {
		// TODO Auto-generated constructor stub
	}
	public Account(int accountNumber, String accountType, double accountBalance) {
		this.accountNumber = accountNumber;
		this.accountType = accountType;
		this.accountBalance = accountBalance;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	@Override
	public int hashCode() {
		return Objects.hash(accountNumber); 
	}
	@Override
	public boolean equals(Object obj) {
		if(obj == null)
		   return false; 
		if(this == obj) 
		   return true; 
		if(!(obj instanceof Account))
		   return false; 
		Account other = (Account) obj;
		if(this.accountNumber == other.accountNumber)
			return true; 
		return false; 
	}
	@Override
	public String toString() {
		return String.format("%-20d%-10s%10.2f",accountNumber,accountType,accountBalance); 
	}
	@Override
	public int compareTo(Account o) {
		return this.accountNumber - o.accountNumber;  
	}
}
// name, address , email)
class Customer{
	private String name; 
	private String address; 
	private String email; 
	public Customer() {
		// TODO Auto-generated constructor stub
	}
	public Customer(String name, String address, String email) {
		this.name = name;
		this.address = address;
		this.email = email;
	}
	@Override
	public String toString() {
		return String.format("%-20s%-10s%-5s",name,address,email); 
	}
}
public class Program {
	private static Scanner sc = new Scanner(System.in); 
	//private static Map<Account,Customer> map = new HashMap<>();
	//private static Map<Account,Customer> map = new LinkedHashMap<>();
	private static Map<Account,Customer> map = new TreeMap<>(); 
	
	public static Account[] getAccounts( ) {
		Account[] arr = new Account[3];
		arr[0] = new Account(1001, "Saving", 50000);
		arr[1] = new Account(1002, "Current", 750000);
		arr[2] = new Account(1003, "Loan", 100000);
		return arr; 
	}
	public static Customer[] getCustomer( ) {
		Customer[] arr = new Customer[3];
		arr[0] = new Customer("Sagar", "Pune", "sagar@gmail.com");
		arr[1] = new Customer("Prashant", "Satara", "prashant@yahoo.com");
		arr[2] = new Customer("Amit", "Mumbai", "amit@rediffmail.com");
		return arr;
	}
	public static void addRecords(Account[] acc , Customer[] cus) {
		for(int index = 0 ; index < 3 ; index++) {
			map.put(acc[index], cus[index]); 
		}
	}
	public static void acceptRecord(int[] accountNumber) {
		System.out.println("Enter the accountNumber : ");
		accountNumber[0] = sc.nextInt();  
	}
	public static Customer findRecord(int accountNumber) {
		Account key = new Account(); 
		key.setAccountNumber(accountNumber);
		if(map.containsKey(key)) {
			Customer cus = map.get(key); 
			return cus; 
		}
		return null; 
	}
	public static void printCustomer(Customer c) {
		if(c!=null) {
			System.out.println(c.toString());
		}
		else 
			System.out.println("Customer not found");
	}
	public static boolean removeCustomer(int accountNumber) {
		Account key = new Account(); 
		key.setAccountNumber(accountNumber);
		if(map.containsKey(key)) {
			Customer cus = map.remove(key); 
			System.out.println(cus + " is removed");
			return true; 
		}
		return false; 
	}
	public static void printRecords() {
		if(!map.isEmpty()) {
			Set<Entry<Account, Customer>> entSet = map.entrySet(); 
			for (Entry<Account, Customer> en : entSet) {
				Account key = en.getKey(); 
				Customer value = en.getValue(); 
				System.out.println(key + "  " + value);
			}
		}
	}
	public static int menuList()
	{
		System.out.println("0.Exit");
		System.out.println("1.Add Record");
		System.out.println("2.Find Record");
		System.out.println("3.Remove Record");
		System.out.println("4.Print Record");
		System.out.print("Ennter choice	:	");
		return sc.nextInt();
	}
	public static void main(String[] args) {
		int[] accountNumber = new int[1]; 
		int choice; 
		while((choice = menuList())!=0) {
			switch (choice) {
			case 1:
				Account[] acc = Program.getAccounts(); 
				Customer[] cus = Program.getCustomer(); 
				Program.addRecords(acc, cus);
				break;
			case 2: 
				Program.acceptRecord(accountNumber);
				Customer c = Program.findRecord(accountNumber[0]); 
				Program.printCustomer(c);
				break; 
			case 3:
				Program.acceptRecord(accountNumber);
				boolean removedStatus = Program.removeCustomer(accountNumber[0]); 
				System.out.println(removedStatus ? "Customer is removed " : "Customer not found");
				break; 
			case 4: 
				Program.printRecords(); 
			default:
				break;
			}
		}

	}

}
