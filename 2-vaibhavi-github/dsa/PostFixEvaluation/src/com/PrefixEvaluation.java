package com;

import java.util.Stack;

public class PrefixEvaluation {
//	calculator method
	static int calcOperation(int a,int b,char optr)
	{
		int result=0;
		switch(optr)
		{
			case '+' : System.out.print("hello |"+optr+" ");return a + b;
			case '-' : return a - b;
			case '*' : return a * b;
			case '/' : return a / b;
			case '$' : return (int)Math.pow(a, b);
		}
		return result;
	}
	
// postfix converter
	static int convToPostfix(String ostr) {
		StringBuffer sb = new StringBuffer(ostr);
		String str = sb.reverse().toString();
		Stack<Integer> stack = new Stack<Integer>();
		for (int i=0; i<str.length();i++)
		{
			if(Character.isDigit(str.charAt(i)))
			{
				//converting before push
				//push to stack	
				stack.push(Integer.parseInt(Character.toString(str.charAt(i))));
			}
			else {
				//pop two elem from stack
				int b = stack.pop();
				int a = stack.pop();
//				//lets say b and a popped and str[i] is operator
				//pass it to another method: result = calcOperation(op1,op2,optr)
				int res = calcOperation(a, b, str.charAt(i));
				//push result back to stack
				stack.push(res);
			}
		}
		return stack.pop(); //in the end result will remain..
//		return 0;
	}
	public static void main(String[] args) {
//		String str = "12+(3-2)/";
		String str = "+42-52";
		int result = convToPostfix(str);		
		System.out.println("postfix conversion of "+str+" is "+ result);
	}

}

