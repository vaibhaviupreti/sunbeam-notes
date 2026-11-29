package com.karad;

import com.hinjewadi.A;

public class D extends A {
	public void display( ) {
		//System.out.println(a); // NOT OK -- private 
		//System.out.println(b); // NOT OK -- default 
		System.out.println(c); // OK -- protected 
		System.out.println(d); // OK -- public 
	}
}
