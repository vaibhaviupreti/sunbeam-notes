package com.sunbeam;

import java.util.ArrayList;
import java.util.List;
@Deprecated
class MyClass{
	@Deprecated
	public void oldMethod( ) {
		//TODO
	}
	public void newMethod( ) {
		//TODO
	}
}
public class Program {

	@SuppressWarnings("unused")
	public static void main1(String[] args) {
		
		@SuppressWarnings("rawtypes")
		List list = new ArrayList();  
		String str = "Hello"; 

	}
	public static void main(String[] args) {
		MyClass obj = new MyClass(); 
		obj.oldMethod(); 
		
		obj.newMethod(); 
	}

}
