package com.sunbeam;
class Test{
	private int num1; 
	private int num2;
	private static int num3;
	public Test(int num1, int num2) {
		this.num1 = num1;
		this.num2 = num2;
	} 
	//setters 
	public void setNum1(int num1) {
		this.num1 = num1;
	}
	public void setNum2(int num2) {
		this.num2 = num2;
	}
	public static void setNum3(int num3) {
		Test.num3 = num3;
	}
	public int getNum1() {
		return num1;
	}
	public int getNum2() {
		return num2;
	}
	public static int getNum3() {
		return num3;
	}
	static {
		num3 = 200; 
	}
	static {
		num3 = 300; 
	}
	public void displayRecord() {
		System.out.println("num1 : "+num1);
		System.out.println("num2 : "+num2);
		System.out.println("num3 : "+Test.num3);
	}
	
}
public class Program {

	public static void main(String[] args) {
		Test t1 = new Test(10, 20); 
		Test t2 = new Test(30, 40); 
		t1.displayRecord();
		t1.setNum1(1000);
		t1.displayRecord();

	}

}
