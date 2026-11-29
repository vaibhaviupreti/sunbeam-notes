package demo06;

import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

public class Program {

	public static void main(String[] args) {
		TreeSet<String> set = new TreeSet<>(); 
		Collections.addAll(set, "A","B","C","D","E","F","G","I"); 
		
		//System.out.println("set : "+ set.toString());
		
		//System.out.println("First : "+set.first()); //First : A
		  
		//System.out.println("Last : "+set.last()); //Last : I
		 
		//System.out.println("headSet : "+ set.headSet("E")); //headSet : [A, B, C, D]
		
		//System.out.println("tailSet : "+set.tailSet("E")); //[E, F, G, I]
		  
		//System.out.println("subSet : "+set.subSet("C", "G"));//subSet : [C, D, E, F]
		 
		//System.out.println("higher : "+set.higher("D")); //higher : E
		 
		//System.out.println("lower : "+set.lower("D")); //lower : C	
		System.out.print("Descending : ");
		Iterator<String> trav = set.descendingIterator(); //descendingIterator() // traverse set in descending direction
		while(trav.hasNext()) {
			String ele = trav.next(); 
			System.out.print(ele + " ");
		}
		System.out.println();
		System.out.print("DescendingSet : ");
		NavigableSet<String> descSet = set.descendingSet(); //get the descending set (new set)
		System.out.println(descSet + " ");
	}

}




