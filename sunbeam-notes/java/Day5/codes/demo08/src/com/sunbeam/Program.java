package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		Date dt1 = new Date(1, 1, 2020); 
		Date dt2 = new Date(1, 1, 2020); 
		
		boolean flag = (dt1 == dt2); 
		//System.out.println("res : "+flag);
		
		flag = (dt1.equals(dt2)); 
		//if we dont override the equals method then object class equals 
		// method will be called and object class equals method will also 
		// compare the references and references cannot be same 
		//System.out.println("res : "+flag);
	
		
		flag = (dt1.equals(dt2)); 
		//System.out.println("res : "+flag);
		
		flag = (dt1.equals(null));
		//System.out.println("res : "+flag);
		
		flag = (dt1.equals(dt1));
		//System.out.println("res : "+flag);
		
		flag = (dt1.equals("1-1-2000"));
		System.out.println("res : "+flag);
	}

}
