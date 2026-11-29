package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;

public class Program {

	public static void main(String[] args) {
		List<Book> list = new ArrayList<>(); 
		Collections.addAll(list, 
			new Book(4, "The Alchemist", "Novel", 493.23),
		    new Book(1, "The Archer", "Novel", 723.53),
		    new Book(5, "The Fountainhead", "Novel", 652.73),
		    new Book(2, "Atlas Shrugged", "Novel", 872.94),
		    new Book(6, "Harry Potter", "Novel", 423.68),
		    new Book(3, "Lord of Rings", "Novel", 621.53)	
		); 
		System.out.println("Books : ");
		for(Book b : list) {
			System.out.println(b.toString());
		}
		System.out.println();
		int index = 3;
		Book b = list.get(index); 
		System.out.println(b.toString());
		
		System.out.println();
		
		System.out.println("REV :: ");
		ListIterator<Book> trav = list.listIterator(list.size());
		
		while(trav.hasPrevious()) {
			Book bk = trav.previous(); 
			System.out.println(bk.toString());
		}
		System.out.println();
//note : // searching -- find given element -- indexOf(), lastIndexOf(), contains(), remove(obj)
//	to function these methods correctly, the element class (like Book) must have overridden equals() method
//	and equals() should compare on desired fields (like id).
		int id = 5; 
		Book key = new Book(); 
		key.setId(id);
		
		int idx = list.indexOf(key); 
		if(idx!=-1) {
			Book book = list.get(idx); 
			System.out.println(book + " found at index " + idx);
		}
		else 
			System.out.println("Book not found!!");
		System.out.println("Sort on ID : ");
		Collections.sort(list); //Natural ordering 
		for(Book book : list) {
			System.out.println(book.toString());
		}
		System.out.println();
		
		class BookNameComparator implements Comparator<Book>{

			@Override
			public int compare(Book x, Book y) {
				int diff = x.getName().compareTo(y.getName()); 
				return diff; 
			}
			
		}
		System.out.println("Sorted on Name : ");
		Collections.sort(list, new BookNameComparator());
		for(Book book : list) {
			System.out.println(book.toString());
		}
		System.out.println();
		
		class BookPriceComparator implements Comparator<Book>{

			@Override
			public int compare(Book x, Book y) {
				int diff = Double.compare(x.getPrice(),y.getPrice()); 
				return diff; 
			}
			
		}
		System.out.println("Sorted on Price  : ");
		list.sort(new BookPriceComparator());
		for(Book book : list) {
			System.out.println(book.toString());
		}
		
		System.out.println("Max Price book : ");
		Book maxPrice = Collections.max(list , new BookPriceComparator()); 
  		System.out.println(maxPrice.toString());
	
	}

}


