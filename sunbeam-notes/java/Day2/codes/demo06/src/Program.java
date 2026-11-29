import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4}; 
		for(int i : arr)
			System.out.println(i);
	}
	public static void main2(String[] args) {
		 int num1 , num2 , res ; 
		 String op; 
		 Scanner sc = new Scanner(System.in); 
		 System.out.print("num1  : ");
		 num1 = sc.nextInt(); 
		 System.out.print("num2  : ");
		 num2 = sc.nextInt(); 
		 
		 do {
			 
			 System.out.println("Enter + , - , * , / or . to exit");
			 op = sc.next(); 
			 switch (op) {
			case "+":
				res = num1 + num2; 
				System.out.println("Res : "+res);
				break;
			case "-":
				res = num1 - num2; 
				System.out.println("Res : "+res);
				break;
			case "*":
				res = num1 * num2; 
				System.out.println("Res : "+res);
				break;
			case "/":
				res = num1 / num2; 
				System.out.println("Res : "+res);
				break;
			default:
				break;
			}
			
		} while (!op.equals("."));//string cannot work with relational operators 
	}
	
	
	public static void main1(String[] args) {
		String course = "DAC";  
		
		switch (course) {
		case "DAC":
			System.out.println("DAC");
			break;
		case "DBDA":
			System.out.println("DBDA");
			break;
		case "KDAC":
			System.out.println("KDAC");
			break;
	
		default:
			break;
		}

	}

}
