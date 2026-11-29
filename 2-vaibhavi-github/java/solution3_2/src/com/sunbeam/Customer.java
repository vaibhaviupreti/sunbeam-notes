package com.sunbeam;

public class Customer {
	private int accountNumber;
	private int beginningBalance;
	private int totalCharges;
	private int totalCredits;
	private int creditLimit = 20000;
	private int newBalance = 0;
//ctor
	public Customer(int accountNumber, int beginningBalance,int totalCharges, int totalCredits, int creditLimit){
		this.accountNumber=accountNumber;
		this.beginningBalance=beginningBalance;
		this.totalCharges=totalCharges;
		this.totalCredits=totalCredits;
		this.creditLimit=creditLimit;
	}
	
//	methods
	public int getNewBalance() {
		return newBalance;
	}
	
	public int getAccountNo() {
		return accountNumber;
	}

	public void calcNewBalance() {
		int newBal = beginningBalance + totalCharges - totalCredits;
		this.newBalance = newBal;
	}
	
	public void displayNewBalance(){
		System.out.println("New balance: " + this.newBalance);
	}
	
	public void checkCreditLimitOverflow() {
		if(newBalance>creditLimit) 
			System.out.println("Credit limit Exceeded");
		else 
			System.out.println("Credit limit available");
	}
}
