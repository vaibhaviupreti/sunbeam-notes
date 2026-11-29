import java.util.Stack;

public class Tester {
	public static int calculate(int op1, char opr, int op2) {
		switch(opr) {
		case '+': return op1 + op2;
		case '-': return op1 - op2;
		case '/': return op1 / op2;
		case '*': return op1 * op2;
		case '%': return op1 % op2;
		case '$': return (int)Math.pow(op1, op2);
		}
		return 0;
	}
	
	public static int postfixEvaluate(String postfix) {
		//0. create stack to push operands
		Stack<Integer> st = new Stack<Integer>();
		//1. process expression from left to right
		for(int i = 0 ; i < postfix.length() ; i++) {
			//2. extract element of ith index
			char ele = postfix.charAt(i);
			//3. if element is operand
			if(Character.isDigit(ele))
				//3.1 push on stack
				st.push(ele - '0');		// to convert character in digit
			//4. if element is operator
			else {
				//4.1 pop two elements from stack
				int op2 = st.pop();
				int op1 = st.pop();
				//4.2 perform operation
				int res = calculate(op1, ele, op2);
				//4.3 push result on stack
				st.push(res);
			}
		}
		//5. pop result from stack i=and return
		if(!st.isEmpty())
			return st.pop();
		return 0;
	}
	
	public static int prefixEvaluate(String prefix) {
		//0. create stack to push operands
		Stack<Integer> st = new Stack<Integer>();
		//1. process expression from right to left
		for(int i = prefix.length()-1 ; i >= 0 ; i--) {
			//2. extract element of ith index
			char ele = prefix.charAt(i);
			//3. if element is operand
			if(Character.isDigit(ele))
				//3.1 push on stack
				st.push(ele - '0');		// to convert character in digit
			//4. if element is operator
			else {
				//4.1 pop two elements from stack
				int op1 = st.pop();
				int op2 = st.pop();
				//4.2 perform operation
				int res = calculate(op1, ele, op2);
				//4.3 push result on stack
				st.push(res);
			}
		}
		//5. pop result from stack i=and return
		if(!st.isEmpty())
			return st.pop();
		return 0;
	}

	public static void main(String[] args) {
		String postfix = "456*3/+9+7-";
		
		System.out.println("Postfix : " + postfix);
		int result = postfixEvaluate(postfix);
		System.out.println("Result : " + result);
		
		String prefix = "-++4/*56397";
		
		System.out.println("Prefix : " + prefix);
		result = prefixEvaluate(prefix);
		System.out.println("Result : " + result);
	}

}
