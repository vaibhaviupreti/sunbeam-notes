package com.sunbeam;

//Effectively all methods in final class are final methods.
final class Time{
	private int hrs,mins ,secs; 
	public Time() {
		// TODO Auto-generated constructor stub
	}
	public Time(int hrs, int mins, int secs) {
		this.hrs = hrs;
		this.mins = mins;
		this.secs = secs;
	}
	public void display( ) {
		System.out.printf("%d-%d-%d",hrs,mins,secs);
	}
}
//The final class cannot be extended into a sub-class. Compiler raise error, if inherited.
/*
class GoodTime extends Time{
	//TODO 
}*/
public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
