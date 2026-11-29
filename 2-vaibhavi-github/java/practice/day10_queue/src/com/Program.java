package com;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Program {
	public static void main(String[] args) {
		Deque<String> q = new ArrayDeque<>();
		q.offer("One");
		q.offer("Two");
//		q.offerFirst("Two");
		q.offerLast("Three");
		q.offer("Four");
		q.offerLast("Five");
		q.offer("Six");
		
		while(!q.isEmpty()) {
			System.out.println("Elem: " + q.peek());
			q.poll();		}
	}
	
	
	public static void main1(String[] args) {
//		queue created
//		Queue<String> queue = new LinkedList<>();
		Queue<String> queue = new ArrayDeque<>();
//		adding
//		queue.offer("Aman");
//		queue.offer("Neeta");
//		queue.offer("Philips");
//		queue.offer("Michael");
		
//		queue.add("Aman");
//		queue.add("Neeta");
//		queue.add("Philips");
//		queue.add("Michael");
		
//		queue.offerFirst("Aman"); //will not work in queue //singly list
		queue.add("Neeta");
		queue.add("Philips");
		queue.add("Michael");
		
//		System.out.println("First element: " + queue.peek());
		
//		queue.poll();
		
		while(!queue.isEmpty()) {
			
			System.out.println("Elem-1: " + queue.peek());
			queue.poll();
//			System.out.println("Elem-T: " + queue.peek());
		}
	}
}
