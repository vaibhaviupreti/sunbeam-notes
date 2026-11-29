package tester;
import java.util.Scanner;

import com.app.geometry.*;

public class TestPoint {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter x1 coordinate");
		int x1 = sc.nextInt();
		
		System.out.println("Enter y1 coordinate");
		int y1 = sc.nextInt();
		
		System.out.println("Enter x2 coordinate");
		int x2 = sc.nextInt();
		
		System.out.println("Enter y2 coordinate");
		int y2 = sc.nextInt();
		
		Point2D p1 = new Point2D(x1,y1);
		System.out.println("Point 1 values: "+p1.getDetails());
		Point2D p2 = new Point2D(x2,y2);
		System.out.println("Point 2 values: "+p2.getDetails());
		
		boolean b = p1.isEqual(p2);
		if(b==true) {
			System.out.println("Are points equal? " + b);
		}
		else {
			double dist = p1.calculateDistance(p2);
			System.out.println("The distance between 2 points is " + dist);
		}
	}

}
