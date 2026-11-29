package com.sunbeam;

import java.io.FileReader;
import java.nio.charset.Charset;
import java.util.SortedMap;

public class Program {

	
	public static void main(String[] args) {
		int data; 
		try(FileReader rd = new FileReader("File2.txt")){
			while((data = rd.read())!=-1) {
				System.out.print((char)data);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}
