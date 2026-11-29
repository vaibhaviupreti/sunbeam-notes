package com.sunbeam;

public class Program {
	
	//sum of arg passed on command line 
	public static void main(String[] args) {
		int sum = 0; 
		for (int i = 0; i < args.length; i++) {
			String arg = args[i];
			sum = sum + Integer.parseInt(arg); 
		}
		System.out.println("Res : "+sum);

	}

}
