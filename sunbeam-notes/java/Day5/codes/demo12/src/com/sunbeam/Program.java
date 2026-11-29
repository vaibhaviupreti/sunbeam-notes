package com.sunbeam;

interface A {
	void f1();
	void f3();
}

interface B {
	void f3();
}

class Test implements A, B {

	@Override
	public void f1() {
		System.out.println("Test.f1()");

	}
	@Override
	public void f3() {
		System.out.println("Test.f3()");
	}
}

public class Program {

	public static void main(String[] args) {
		B obj = new Test(); 
		obj.f3();
	}
	public static void main1(String[] args) {
		A obj = new Test(); 
		obj.f1();
		obj.f3();

	}

}
