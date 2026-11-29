package com.sunbeam;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Project {
	static Scanner sc = new Scanner(System.in);
	public static int menu() {
		System.out.println("0.Exit");
		System.out.println("1.WriteRecord");
		System.out.println("2.ReadRecord");
		System.out.print("Enter the choice : ");
		return(sc.nextInt());
	}
	
	public static void writeRecord(String path) throws IOException {
		try(FileWriter fw = new FileWriter(path)){
			for(int i='A';i<='Z';i++) {
				fw.write(i);
			}
		}
	}
	
	public static void readRecord(String path) throws FileNotFoundException, IOException {
		try(FileReader fr = new FileReader(path)){
			int data;
			while((data = fr.read())!=-1) {
				System.out.println((char)data); //ABCD...
			}
			System.out.println();
		}
		
	}
	
	public static void main(String[] args) {
		String path = "File.txt";
		int choice;
		while((choice=menu())!=0) {
			try {
				switch (choice) {
				case 1: {
					writeRecord(path);
					break;
				}
				case 2: {
					readRecord(path);
					break;
				}
				case 0:
					System.exit(0);
				default:
					System.out.println("Invalid input");
				}
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		
	}
}
