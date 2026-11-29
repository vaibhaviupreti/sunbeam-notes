package com.app.fruits;

import java.util.Scanner;

//this is a tester class
public class FruitBasket {
	public static void main(String[] args) {
		//take basket size
		System.out.print("enter basket size: ");
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		
		//creating fruit basket - array of size provided by the user
		Fruit[] basket= new Fruit [size];
		int counter = 0;
				
		
		//menu	
		 while (true) {
			  System.out.println("\n--- MENU ---");
	          System.out.println("0. Exit");
	          System.out.println("1. Add Mango");
	          System.out.println("2. Add Orange");
	          System.out.println("3. Add Apple");
	          System.out.println("4. Display names of all fruits");
	          System.out.println("5. Display details of all fresh fruits");
	          System.out.println("6. Display tastes of stale fruits");
	          System.out.println("7. Mark a fruit as stale (by index)");
	          System.out.println("8. Mark all sour fruits as stale");
	          System.out.print("Enter your choice: ");
	          int choice = sc.nextInt();	
	          
	          switch(choice) {
	          case 1: //Add Mango
	        	  if(counter<size) {
	        		  System.out.println("Enter color: ");
	        		  String color = sc.next();
	        		  System.out.println("Enter weight: ");
	        		  double weight = sc.nextDouble();
	        		  basket[counter]= new Mango(color ,weight);
	        	  }else {
	        		  System.out.println("The bucket is full!");
	        	  }
	        	  break;
	          case 2: //Add Orange
	        	  if(counter<size) {
	        		  System.out.println("Enter color: ");
	        		  String color = sc.next();
	        		  System.out.println("Enter weight: ");
	        		  double weight = sc.nextDouble();
	        		  basket[counter]= new Orange(color ,weight);
	        	  }else {
	        		  System.out.println("The bucket is full!");
	        	  }
	        	  break;
	          case 3: //Add Apple
	        	  if(counter<size) {
	        		  System.out.println("Enter color: ");
	        		  String color = sc.next();
	        		  System.out.println("Enter weight: ");
	        		  double weight = sc.nextDouble();
	        		  basket[counter]= new Apple(color ,weight);
	        	  }else {
	        		  System.out.println("The bucket is full!");
	        	  }
	        	  break;
	          case 4: //Display fruit names
	        	  System.out.println("Fruits in basket: ");
	        	  for(Fruit f : basket) {
	        		  if(f!=null) {
	        			  System.out.println(f.getName());
	        		  }else {
	        			  System.out.println("The bucket is Empty.Please add some items!");
		        	  }
	        	  }        	  
	        	  break;
	          case 5: //Display details of fresh fruits
	        	  for(Fruit f : basket) {
	        		  if(f!=null && f.getIsFresh()) {
	        			  System.out.println(f.toString());
	        		  }
	        	  }
	        	  break;
	          case 6: //Display tastes of stale fruits
	        	    for (Fruit f : basket) {
	        	        if (f != null && !(f.getIsFresh())) {
	        	            System.out.println("Taste of " + f.getName() + " is " + f.taste());
	        	        }
//	        	        else {
//	        	        	System.out.println(f.getName() + "is not Stale.");
//	        	        }
	        	    }
	        	    break;
	          case 7: //Mark fruit stale 
	          {
	        	  sc.nextLine(); //for taking previous /n(ln)
	        	  System.out.println("Set Fruit Stale. Enter fruit index from follwing: ");
	        	  
	        	  for(int i=0 ; i<basket.length ; i++){
	        		  
	        		  System.out.println("Index: " + (i+1) + " " + basket[i].getName());
	        	  }
	        	  int index = sc.nextInt(); //1
	        	  System.out.println("index got: "+ index); 
	        	        if(index<basket.length && basket[index-1] != null) {
	        	            basket[index].setIsFresh(false);
	        	            System.out.println("Fruit at index " + basket[index] + ": " + basket[index].getName() + " marked as stale.");
	        	    }
	        	        else {
	        	        	 System.out.println("Fruit not found in the basket.");
	        	        }
	        	    break;
	          }
	        	  
	          case 8: //Mark fruit fresh 
	        	  for(Fruit f:basket) {
	        		  f.setIsFresh(true);
	        	  }
	        	  break;
	          case 0:
                  System.out.println("Exiting program...");
                  sc.close();
                  return;
              default: System.out.println("Invalid choice!");        	  
	          
	          }
	          counter++;
		  }
	            
	

		

//		display all fruits
//		display name,color,weight,taste
//		display taste of stale
//		mark as stale
//		mark sour->stale
	}
}
















