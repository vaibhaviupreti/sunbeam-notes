package stack;

public class ArrayForStack {
	private int arr[];
	private int SIZE,top = -1;
	public  ArrayForStack(int SIZE) {
		this.arr = new int[SIZE];
		this.SIZE = SIZE;
		this.top = -1;	//pointer to the element
	}
	
	public boolean isEmpty()
	{		
		if(top==-1)
			return true;
		return false;
	}
	
	public boolean isFull()
	{		
		if(top==SIZE-1)
			return true;
		return false;
	}
	
//	always push at top
	public void push(){
		//
	}

//	always pop from top
	public int pop(){
		//code
		return SIZE;
	}
	
	//always peek from top
	public void peek(){
		//code
	}
	
}
