package com.sunbeam;

import java.util.ArrayDeque;
import java.util.Deque;

public class Program {

	public static void main1(String[] args) {
		//Deque as a Stack 
		Deque<Integer> q = new ArrayDeque<>(); // LinkedList( ); 
		q.offerFirst(10);
		q.offerFirst(20);
		q.offerFirst(30);
		q.offerFirst(40);
		
		while(!q.isEmpty()) {
			System.out.println("Ele : "+q.pollFirst());
		}

	}
	public static void main(String[] args) {
		//Deque as a Queue 
		Deque<Integer> q = new ArrayDeque<>(); // LinkedList(); 
		q.offerLast(10);
		q.offerLast(20);
		q.offerLast(30);
		q.offerLast(40);
		while(!q.isEmpty()) {
			System.out.println("Ele : "+q.pollFirst());
		}
	}

}
