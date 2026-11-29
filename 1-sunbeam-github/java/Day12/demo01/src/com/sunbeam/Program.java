package com.sunbeam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Program {

	public static void main1(String[] args) {
		Integer[] arr = {10,20,30,40,50}; 
		
		Stream<Integer> strm = Arrays.stream(arr); 
		
		strm
		.forEach(e -> System.out.println(e));
	}
	public static void main2(String[] args) {
		List<String> list = new ArrayList<>(); 
		list.add("A sequence of elements supporting sequential and parallel aggregate operations.");
		list.add("In addition to Stream, which is a stream of object references, there are primitive specializations for IntStream.");
		list.add("To perform a computation, stream operations are composed into a stream pipeline.");	
		
		Stream<String> strm = list.stream(); 
		
		strm
		.flatMap(word -> Arrays.stream(word.split(" ")))
		.forEach(e -> System.out.println(e));
	}
	public static void main3(String[] args) {
		Set<Integer> set = new HashSet<>(); 
		Collections.addAll(set, 1,2,3,4,5,6,7,8,9,10); 
		
		Stream<Integer> strm = set.stream(); 
		
		Integer res = strm.reduce(0, (a,b) -> a + b);
		
//		Integer res = strm.reduce(0, (a,b) -> {
//			System.out.println(" a " + a + " b " + b);
//			return a + b; 	
//		});
		System.out.println("Res : "+res);
 	}
	public static void main4(String[] args) {
		int num = 5; 
		Stream<Integer> strm = Stream.iterate(1, i -> i + 1).limit(10); 
		
		strm
		.map(i -> i * num)
		.forEach(e -> System.out.println(e));
	}
	public static void main(String[] args) {
		//A sequence of primitive int-valued elements
		IntStream strm1 = IntStream.of(1,2,3,4,5,6,7,8,9,10);
		
		//strm1
		//.forEach(e -> System.out.println(e));
	
		IntStream strm2 = IntStream.of(1,2,3,4,5,6,7,8,9,10);
		
		//there is auto-boxing and auto-unboxing 
		int res = strm2.reduce(0, (a,b) -> a + b); 
		//System.out.println("res : "+res);
		
		IntStream strm3 = IntStream.iterate(1, i -> i + 1).limit(10); 
		int num = 5; 
//		strm3
//		.map(i -> i * num)
//		.forEach(e -> System.out.println(e));
		
		IntStream strm4 = IntStream.iterate(1, i -> i + 1).limit(10);
		
		IntSummaryStatistics sumStats = strm4.summaryStatistics(); 
		System.out.println("sumStats : "+sumStats);
	}

}



