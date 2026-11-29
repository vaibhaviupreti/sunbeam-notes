class Person{
	private String name; 
	int age; 
	
	public Person( ) {
		System.out.println("public Person( )");
		this.name = "Rohan"; 
		this.age = 31; 
		
	}
	public Person(String name, int age) {
		this( ); 
		System.out.println("public Person(String name, int age) "); 
	}
	public void printRecord( ) {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
}
public class Program {

	public static void main(String[] args) {
		Person p1 = new Person("Abc" , 31);   
		p1.printRecord();

	}

}
/*
class Person{
	private String name; 
	int age; 
	
	public Person( ) {
		this("Rohan",31); // ctor chaining 
		System.out.println("public Person( )");
		
	}
	public Person(String name, int age) {
		System.out.println("public Person(String name, int age)");
		this.name = name; 
		this.age = age; 
	}
	public void printRecord( ) {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
}
public class Program {

	public static void main(String[] args) {
		Person p1 = new Person(); // parameterless ctor  
		p1.printRecord();

	}

}
*/
