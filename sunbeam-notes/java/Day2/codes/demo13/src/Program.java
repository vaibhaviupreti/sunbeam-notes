import java.util.Calendar;
import java.util.Scanner;

//Step1: Understand requirement and Declare the class 
class Date{
	//Step2: Declare the fields 
	//Step4: access modifiers 
	private int day; 
	private int month; 
	private int year; 
	
	public Date( ) {
		System.out.println("public Date( ) ");
		Calendar c = Calendar.getInstance(); 
		this.day = c.get(Calendar.DATE); 
		this.month = c.get(Calendar.MONTH) + 1; 
		this.year = c.get(Calendar.YEAR); 
	}
	public Date(int day , int month , int year) {
		System.out.println("public Date(int day , int month , int year)");
		this.day = day;  
		this.month = month;  
		this.year = year;  
	}
	public void acceptDate( ) {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Day : "); 
		day = sc.nextInt(); 
		
		System.out.print("Month : "); 
		month = sc.nextInt(); 
	
		System.out.print("Year : "); 
		year = sc.nextInt(); 
	
	}
	public void printDate( ) {
		System.out.println(day + "/" + month + "/" + year);
	}
	 
}
public class Program {
	
	public static void main(String[] args) {
		Date dt1 = new Date(1,1,2000); // on dt1 parameterized ctor will get called 
		dt1.printDate();
		Date dt2 = new Date(); // on dt2 parameter-less ctor will get called  
		dt2.printDate(); 
	}
	public static void main2(String[] args) {
		Date dt1; // no ctor will get called 
	}
	public static void main1(String[] args) {
		 
		Date dt1 = new Date(); // on dt1 parameter-less ctor will get called  
		dt1.printDate(); 
		 
		
	}

}
