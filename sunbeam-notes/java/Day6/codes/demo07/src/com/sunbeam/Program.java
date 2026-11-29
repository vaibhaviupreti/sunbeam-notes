package com.sunbeam;

public class Program {

	public static void main1(String[] args) {
		StringBuffer sb = new StringBuffer(); 
		sb.append("Nilesh"); //append(String) 
		sb.append('M'); // append(char) 
		sb.append(75.45); // append(double) 
		sb.append(40); // append(int) 
		
		String str = sb.toString(); 
		
		System.out.println("str : "+str);
	}
	public static void main2(String[] args) {
		 // capacity is size of internal char array
	     // length is number of chars stored in that array
		StringBuffer sb1 = new StringBuffer();
		sb1.append("0123456789"); 
		System.out.printf("Capacity : %d length : %d\n",sb1.capacity(),sb1.length()); // Capacity : 16 length : 10
		sb1.append("ABCDEF"); 
		System.out.printf("Capacity : %d length : %d\n",sb1.capacity(),sb1.length()); // Capacity : 16 length : 16
		sb1.append("GHIJKL"); 
		System.out.printf("Capacity : %d length : %d\n",sb1.capacity(),sb1.length()); //Capacity : 34 length : 22
	}
	public static void main3(String[] args) {
		StringBuffer sb = new StringBuffer("Sunbeam"); 
		sb.reverse(); 
		System.out.println(sb.toString());
	}
	public static void main4(String[] args) {
		StringBuffer sb1 = new StringBuffer("Sunbeam"); 
		StringBuffer sb2 = new StringBuffer("Sunbeam");
		
		System.out.println("(sb1 == sb2) " + (sb1 == sb2));
		System.out.println("(sb1.equals(sb2)) " + (sb1.equals(sb2)));
	}
	public static void main5(String[] args) {
	// StringBuffer (since Java 1.0) is thread-safe.
	// Internally uses synchronization objects, which slow down the execution.
	// StringBuilder (since Java 5.0) is not thread-safe.
	//Not using synchronization objects, due to which it is faster than StringBuffer.
	// StringBuilder methods are same as StringBuffer methods.
	   StringBuilder sb1 = new StringBuilder("Sunbeam"); 
	   sb1.reverse(); 
	   System.out.println("str : "+sb1.toString());
	}
	public static void main6(String[] args) {
		String str = "Sunbeam"; 
		StringBuffer sb1 = new StringBuffer("Sunbeam"); 
		System.out.println("(str.equals(sb1) "  + str.equals(sb1.toString()));
	}
	public static void main(String[] args) {
		class Box{
			private int length; 
			private int breadth; 
			private int height; 
			public Box() {
				// TODO Auto-generated constructor stub
			}
			public Box(int length, int breadth, int height) {
				super();
				this.length = length;
				this.breadth = breadth;
				this.height = height;
			}
			/*
			//creating string with string concatenation is not efficient( space and time)
			@Override
			public String toString() {
				return "Box [length=" + length + ", breadth=" + breadth + ", height=" + height + "]";
			}*/ 
			
			/*
			//more efficient than string concatenation -- String.format() since Java 5.0
			@Override
			public String toString() {
				return String.format("length : %d breadth : %d height : %d",length,breadth,height);
			}*/ 
			
			/*
			//more efficient than string concatenation -- Since Java 1.0
			@Override
			public String toString() {
				StringBuffer sb1 = new StringBuffer(); 
				
				sb1.append("Length : "); 
				sb1.append(length); 
				sb1.append(",Breadth : "); 
				sb1.append(breadth); 
				sb1.append(",Height : "); 
				sb1.append(height); 
				
				return sb1.toString(); 
				
				
			}*/ 
			//more efficient than StringBuffer -- Since Java 5.0
			@Override
			public String toString() {
				StringBuilder sb1 = new StringBuilder(); 
				
				String str =
						 sb1.append("Length : ")
						 .append(length)
						 .append("Breadth : ") 
						 .append(breadth) 
						 .append("Height : ")
						 .append(height)
						 .toString(); 
				return str; 
				
			}
			
		}
		Box b1 = new Box(10, 20, 30); 
		System.out.println(b1.toString());
		
	}

}





