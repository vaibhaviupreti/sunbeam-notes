package com.sunbeam;
class Fraction implements Comparable<Fraction> {
	private int n; 
	private int d; 
	
	public Fraction(int n, int d) {
		this.n = n;
		this.d = d;
	}
	public double value( ) {
		return n/d; 
	}

	@Override
	public int compareTo(Fraction o) {
		if(this.value() == o.value())
			return 0; 
		if(this.value() > o.value())
			return 1; 
		else 
			return -1; 
	}
	
}
public class Program {

	public static void main(String[] args) {
		Fraction f1 = new Fraction(10, 2); 
		Fraction f2 = new Fraction(10, 2); 
		//int res = f1.compareTo("10/2"); //Type-checking at compile time
		//System.out.println("Res : " +res);
	}

}
