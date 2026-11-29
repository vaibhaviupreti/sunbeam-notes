package linear_search;

import java.util.Scanner;

public class Tester {
	static int [] arr = {10,20,10,30,10,20};
	
	public static int findNthOccurence(int num,int n)
	{
		int count=0, index=-1;
		for(int i=0 ; i<arr.length ; i++)
		{
			if(num==arr[i])
			{
//				count+=1;
				count=count+1;
				index=i;
				if(count == n ) {
					 return index;	
				}
			}
		}
		return index;
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number and its pos you want to search: ");
		System.out.println("element 10 and 2 occurences. Ans: " + findNthOccurence(10, 5));
	}
}
