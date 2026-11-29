package com.sunbeam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class Program {
	public static void main1(String[] args) {
		Integer[] arr = { 10, 20, 30, 40 }; // array
		Stream<Integer> strm = Arrays.stream(arr); // stream
		strm.forEach(e -> System.out.println(e)); // terminal
	}

	public static void main2(String[] args) {
		List<String> list = new ArrayList<>(); // list (arraylist-because order matters)//set woul not preserve order
		// arraylist - default/faster
		list.add("this is string");
		list.add("I have a pen"); // list item
		Stream<String> strn = list.stream(); // stream - String
		strn.forEach(e -> System.out.println(e));

		System.out.println(" ---------- ");

		Stream<String> stream1 = list.stream();
		stream1.flatMap(word -> Arrays.stream(word.split(" "))).forEach(e -> System.out.print(e + ","));

		System.out.println("");
		System.out.println(" ---------- ");

		Stream<String> stream2 = list.stream();
		stream2.map(word -> word.split(" ")) // map returns Stream<String[]>
				.forEach(e -> System.out.println(Arrays.toString(e)));
//	    .forEach(arr -> System.out.println(Arrays.toString(arr)));

		System.out.println(" ---------- ");

		String[] arry = { "this", "is", "code" };
		System.out.println(Arrays.toString(arry));

		System.out.println(" ----stream,split by ' ' ------ ");

		List<String> list1 = new LinkedList<>();

		List<String> list2 = new ArrayList<>();
		list2.add("I am writing a line of code");
		list2.add("then continuing..");

		Stream<String> myStream = list2.stream();
		//split → array → Arrays.stream → flatMap → final stream,
		myStream
		.flatMap(words -> Arrays.stream(words.split(" ")))
		.forEach(System.out::println);
		
		//notes
//		word.split(" ") → splits a sentence into an array of strings (words).

//		Arrays.stream(...) → converts the array into a Stream<String>, because flatMap works on streams, not arrays.

//		flatMap(...) → takes these multiple streams (one per sentence) and flattens them into a single stream.

//		The resulting flattened stream contains all words from all sentences, which can then be processed further (like forEach).
		
//		Each sentence produces a mini-stream

//		flatMap merges all mini-streams into one continuous stream of words

	}
	
	public static void main3(String [] args) {
//		why set?
//		Set automatically removes duplicate values. //insertion order not maintained - not a problem. List would have preserved duplicates too
		Set<Integer> set = new HashSet<>();
		
//		quick way to populate set
		Collections.addAll(set, 1,2,3,4,5); //set.add(1),set.add(2),... so on
		Stream<Integer> stream1 =  set.stream();
//		Set: [1,2,3,...,10]  --->  Stream: 1 → 2 → 3 → ... → 10
		Integer res = stream1.reduce(0, (a,b)->a+b);
		System.out.println("R: "+res);
		
//		notes
//		HashSet = a collection of unique elements.
//
//		Key points:
//
//		No duplicates allowed
//
//		Unordered (the iteration order may differ)
//
//		Fast add, contains, and remove operations
	}
	
	public static void main4(String[] args) {
		int num = 5; 
//		i -> i + 1 is a lambda expression.
//		It’s just short-hand for implementing a functional interface.
//		Functional interface = an interface with exactly one abstract method.
		Stream<Integer> strm = Stream.iterate(1, i -> i + 1).limit(10); 
		
		strm
		.map(i -> i * num)
		.forEach(e -> System.out.println(e));
	}
	
	public static void main(String [] args) {
		Stream<Integer> strm = Stream.iterate(null, null)
	}
}

//public static void main(String [] args) {

//Streams, flatMap, Arrays.stream, etc., are abstract concepts. They don’t store data; they’re like “pipelines”