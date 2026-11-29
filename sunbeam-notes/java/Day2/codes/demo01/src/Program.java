
public class Program {

	public static void main1(String[] args) {
		//treating primitive as object 
		int a = 10; // primitive type 
		Integer i = new Integer(a); //primitive to wrapper 
		
		//type conversions 
		float f = i.floatValue(); // Returns the value of this Integer as a float 
		double d = i.doubleValue(); //Returns the value of this Integer as a double
		long l = i.longValue(); //Returns the value of this Integer as a long
		byte by = i.byteValue(); //Returns the value of this Integer as a byte
		
		//Byte b = new Byte(by); 
		//String str = b.toString(); 
		
	}
	public static void main2(String[] args) {
		int a = 10; 
		int b = 20; 
		int maxNumber = Integer.max(a, b); 
		System.out.println("Number : "+maxNumber);
		
		int minNumber = Integer.min(a, b); 
		System.out.println("minNumber : "+minNumber);
	}
	public static void main(String[] args) {
		System.out.println("MaxValue : "+Integer.MAX_VALUE);
		System.out.println("MinValue : "+Integer.MIN_VALUE);
	}

}
