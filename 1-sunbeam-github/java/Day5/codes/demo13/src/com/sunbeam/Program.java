package com.sunbeam;
interface A{
	void f1( ); 
	void f2( ); 
	void f3( ); 
}
abstract class Test implements A{

	@Override
	public void f1() {}
	@Override
	public void f2() {}
	@Override
	public void f3() {}
}
class B extends Test{
	@Override
	public void f1() {
		System.out.println("B.f1()");
	}
}
class C extends Test{
	@Override
	public void f2() {
		System.out.println("C.f2()");
	}
}
public class Program {
	public static void main(String[] args) {
		A obj = new C( ); //polymorphic declaration 
		obj.f2();
	}
	public static void main1(String[] args) {
		A obj = new B( ); //polymorphic declaration
		obj.f1();

	}

}
