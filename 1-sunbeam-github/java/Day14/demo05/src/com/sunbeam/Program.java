package com.sunbeam;
class Outer{
	static int outerField1 = 10; 
	int field = 20; 
	static int outerField3 = 30;
	class Inner{
		final static int innerField1 = 40; 
		int field = 50; 
		final static int innerField3 = 60;
		
		public void display( ) {
			//System.out.println("outerField1 : "+outerField1); //OK
			//System.out.println("field : "+Outer.this.field); //20 
			//System.out.println("outerField1 : "+outerField3); //30
			
			System.out.println("innerField1 : "+innerField1); //OK
			System.out.println("field : "+field); //OK
			System.out.println("innerField3 : "+innerField3); //OK
		}
	}
}
public class Program {

	public static void main(String[] args) {
		Outer outer = new Outer(); 
		Outer.Inner inObj = outer.new Inner(); 
		inObj.display();

	}

}
