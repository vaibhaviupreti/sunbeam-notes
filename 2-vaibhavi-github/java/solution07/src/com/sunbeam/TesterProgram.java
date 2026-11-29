package com.sunbeam;
import java.util.Scanner;

public class TesterProgram {
	static Scanner sc = new Scanner(System.in);
	
	public static void getStringFromUser() throws ExceptionLineTooLong{
		System.out.println("Enter a string or 0 to end the loop ");
		String newStr = sc.nextLine();
		if(newStr.length()>80) throw new ExceptionLineTooLong("Line length is too long.",newStr.length()); //message, line length 
		else System.out.println(newStr);
	}
	
	public static void main(String[] args) throws ExceptionLineTooLong {    //telling compiler that this class can throw exception
		
		while(true) {
			try {
				getStringFromUser();
			}catch(ExceptionLineTooLong e){
				System.out.println(e.getMessage());
			}
		}
		
	}

}