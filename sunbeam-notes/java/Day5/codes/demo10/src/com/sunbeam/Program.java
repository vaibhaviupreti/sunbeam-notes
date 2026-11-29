package com.sunbeam;
interface A{
	/*public abstract*/void f1(); 
}
interface B{
	/*public abstract*/void f1(); 
}
// multiple interface inheritance 
class Test implements A , B {

	@Override
	public void f1() {
		System.out.println("Test.f1()");
	}
	
}
public class Program {

	public static void main(String[] args) {
		//A obj = new Test(); 
		//obj.f1();
		
		B obj = new Test(); 
		obj.f1();
	}

}
