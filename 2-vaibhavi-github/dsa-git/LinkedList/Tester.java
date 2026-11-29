package com;

public class Tester {
	public static void main(String [] args)
	{
		System.out.println("hello..");
		LinkedListOpn list = new LinkedListOpn();
		list.addAtFirst(100);
		list.addAtFirst(200);
		list.addAtFirst(300);
		list.display();
		list.deleteFromFirst();
		list.display();
				
	}
}
