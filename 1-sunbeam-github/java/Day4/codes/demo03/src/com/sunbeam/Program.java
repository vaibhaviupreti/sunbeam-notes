package com.sunbeam;
class Chair{
	private int height , weight; 
	private static int price = 300; // field init 
	public Chair() {
		// TODO Auto-generated constructor stub
	}
	public Chair(int height, int weight) {
		this.height = height;
		this.weight = weight;
	}
	public static void setPrice(int price) {
		Chair.price = price;
	}
	public static int getPrice() {
		return price;
	}
	public void display( ) {
		//System.out.printf("Height : %d weight : %d price : %d",this.height,this.weight,this.price); // MISLEADING -- NOT OK
		System.out.printf("Height : %d\nweight : %d\nprice : %d\n",this.height,this.weight,Chair.price); //Readable -- OK 
	}
}
public class Program {

	public static void main(String[] args) {
		Chair c1 = new Chair(10,20);
		Chair c2 = new Chair(30, 40); 
		c1.display();
		c2.display();
		
		//Chair.price = 2000; // price is private we cannot access it outside the class  
		Chair.setPrice(2000);
		c1.display();
		c2.display();
		
		System.out.println("Updated Price : "+Chair.getPrice());

	}

}
