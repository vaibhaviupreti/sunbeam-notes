package com.sunbeam;

public class StringBased {
//	method to reverse a string
	public static String reverseString(String s) {
		StringBuffer sb1 = new StringBuffer(s);
		String str = sb1.reverse().toString();
		return str ;		
	}
	
//	method to check if string is palindrome
	public static void stringIsPalindrome(String s) {
		String str = s.toLowerCase();
		if(str.equals(reverseString(str))) {
			System.out.println("String is palindrome! " + "String: " + s + " reverse: " + reverseString(s));
		}else {
			System.out.println("String is not palindrome! " + "String: " + s + " reverse: " + reverseString(s));
		}
	}
	
//	method to find total words in the string
//	using trim() , length() and split() methods.
	public static void countWords(String s){
		String arr[] = s.split(" ");
		System.out.println("String passed: "+ s);
		System.out.println("Total words in the given string: " + arr.length);
//		return 0;
	}
	
	public static void main(String[] args) {
		System.out.println("Operations based on string");
		
//		example strings
		String str1 = "Sunbeam";
		String str2 = "Nayan";
		String str3 = "nayan";
		String str4 = "mayan";
		String str5 = "This is a string. I have a car";
		
//		Q1. calling reverseString method
//		System.out.println("Reverse of string " + str1 + " is " + reverseString(str1));
		
//		Q2. checking string is palindrome
//		stringIsPalindrome(str1);
//		stringIsPalindrome(str2);
//		stringIsPalindrome(str3);
//		stringIsPalindrome(str4);
		
		
//		Q3. count number of words in the string
//		using trim() , length() and split() methods.
		countWords(str5);
		
//		------------------------------------------------------------------------------
//		*Note* : please uncomment code to check the implementation of these 3 methods.
//		-------------------------------------------------------------------------------
		
		
	}

}
