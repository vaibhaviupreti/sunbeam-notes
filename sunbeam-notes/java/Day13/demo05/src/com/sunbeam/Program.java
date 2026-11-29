package com.sunbeam;

import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class Program {

	public static void main(String[] args) {
		List<Movie> list = new ArrayList<>();
		list.add(new Movie(1, "Star Wars", 7.5));
		list.add(new Movie(2, "Godfather", 8.0));
		list.add(new Movie(3, "Hidden Figures", 7.0));
		list.add(new Movie(4, "Bruce Almighty", 6.5));
		list.add(new Movie(5, "Forest Gump", 8.5));
		
		try(FileOutputStream fout = new FileOutputStream("movies.txt")){
			try(PrintStream out = new PrintStream(fout)){
				for (Movie m : list) {
					out.printf("%-20d%-10s%10.2f\n",m.getId(),m.getTitle(),m.getRating()); 
				}
			}//out.close(); 
			System.out.println("Movies saved..");
		}//fout.close(); 
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
