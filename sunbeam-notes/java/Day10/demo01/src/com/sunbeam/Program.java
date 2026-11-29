package com.sunbeam;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Program {

	public static void main1(String[] args) {
		//Queue<String> q = new ArrayDeque<String>( );
		Queue<String> q = new LinkedList<>(); 
		q.offer("One"); 
		q.offer("Two"); 
		q.offer("Three"); 
		q.offer("Four"); 
		
		System.out.println("First element is : "+ q.peek());
		while(!q.isEmpty()) {
			System.out.println("Ele : "+q.poll());
		}
		System.out.println("Removing element from empty queue : "+q.poll());

	}
	public static void main(String[] args) {
		Queue<String> q = new ArrayDeque<String>( );
		q.add("One");
		q.add("Two");
		q.add("Three");
		q.add("Four");
		System.out.println("First element is : "+ q.element());
		while(!q.isEmpty()) {
			System.out.println("Ele : "+q.remove());
		}
		System.out.println("Removing element from empty queue : "+q.remove());
	}

}





