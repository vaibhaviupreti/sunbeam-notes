package stack;

import linkedlist.Tester.DataSet;

public class OperationStack {
//	array as stack
	private final DataSet arr[];
	private int SIZE;
	private int top;

	public OperationStack()
	{
		SIZE=5;
		arr = new DataSet[SIZE];
		top=-1;
	}
	
	public boolean isEmpty() {
		return top == -1; //true or false
	}
	
	public boolean isFull() {
		return top == SIZE-1; //true or false
	}
	
	public void push(DataSet data) {
		if(isFull())
			System.out.println("Stack is full");
		else {
			//a. reposition top
			top++;
			//b. add data at top index
			arr[top] = data;
		}
	}
	
	public DataSet pop() {
		DataSet temp = null;
		if(isEmpty())
			System.out.println("Stack is empty");
		else {
			temp = arr[top];
			//a. reposition top
			top--;
		}
		return temp;
	}
	
	public DataSet peek() {
		DataSet temp = null;
		if(isEmpty())
			System.out.println("Stack is empty");
		else {
			//a. read data of top index
			temp = arr[top];
		}
		return temp;
	}
//	end of operations....

}
