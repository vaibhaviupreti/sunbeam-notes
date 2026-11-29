import java.util.ArrayList;
import java.util.List;

public class Program {

	public static void main1(String[] args) {
		//primitive to wrapper --- Boxing 
		int a = 10; 
		Integer b = new Integer(a); // Boxing 
		Integer c = a; // auto-boxing
		
		//wrapper to primitive -- unboxing 
		int d = b.intValue(); // unboxing 
		int e = b; // auto-unboxing 

	}
	public static void main2(String[] args) {
		
		// It will take more memory and time 
		Integer x = 10; // auto-boxing 
		Integer y = 20; // auto-boxing 
		Integer z = x + y; 
		/*
		  	x is auto-unboxed to 10 -- primitive 
		  	y is auto-unboxied to 20 -- primitive 
		  	10 + 20 --> 30 -- primitive 
		  	30 will be auto-boxed to z 
		  	int ---> Integer 
		  
		*/
		System.out.println(z);
	}
	public static void main3(String[] args) {
		int x = 10; 
		Integer y = 20; 
		List list = new ArrayList( );   
		list.add(new Integer(x)); // Boxing 
		list.add(x); // auto-boxing 
		list.add(y); // Integer --> OK 
		
		System.out.println(list);
		
	}
	public static void main(String[] args) {
		Integer x = new Integer(10); 
		System.out.println("Size : "+Integer.SIZE);
	}
}


