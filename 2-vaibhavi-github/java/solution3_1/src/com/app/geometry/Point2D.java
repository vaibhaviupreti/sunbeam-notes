package com.app.geometry;
import java.lang.Math;
public class Point2D {
	private int x;
	private int y;
//	ctor
	public Point2D() {
		// TODO Auto-generated constructor stub
	}
	
	public Point2D(int x, int y) {
		this.x = x;
		this.y = y;		
	}
	
//	methods
	public String getDetails() {
		return "x: "+ x +", y: " + y;
	}
	
//	@Override
//	public boolean equals(Object obj) {
//	    if (this == obj) return true;               // same reference
//	    if (obj == null || getClass() != obj.getClass()) return false; 
//	    Point2D other = (Point2D) obj;              // safe cast
//	    return this.x == other.x && this.y == other.y;
//	}
	
	public boolean isEqual(Point2D other) {
		if(this.x==other.x && this.y==other.y) {
			System.out.println("matched");
			return true;
		}else {
			System.out.println("not matched");
			return false;
		}
	}

	public double calculateDistance(Point2D other) {
		double xVal = other.x - this.x;
		double yVal = other.y - this.y;
		return Math.sqrt(Math.pow(xVal, 2) + Math.pow(yVal, 2));	
	}

}
