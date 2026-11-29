package stack;

public class Tester {
	public static void main(String[] args) {
		System.out.println("Linked List implementation of stack");
		System.out.println("------------------------------------");
		
		LL_Stack stack = new LL_Stack();
		
		stack.displayFirst();
		
//		stack.addFirst(10);
		stack.addFirst(20);
		stack.addFirst(30);
		
		stack.displayFirst();

		int data = stack.removeFirst();
		System.out.println("removed : "  + data);
		
		int data2 = stack.removeFirst();
		System.out.println("removed : "  + data);
		
		stack.displayFirst();
		
		
		
	}

}
