package com.sunbeam;
// java 7 interface 
interface Printable{
	/*public static final*/int number = 10;
	/*public abstract*/void print( ); 
}
//service provider
class Test implements Printable{

	@Override
	public void print() {
		System.out.println("number : " + Printable.number);
	}  
	
}
public class Program {
	
	//service consumer 
	public static void main(String[] args) {
		//Test t1 = new Test(); 
		//t1.print();
		
		Printable p = new Test(); // polymorphic declaration 
		p.print();

	}

}
