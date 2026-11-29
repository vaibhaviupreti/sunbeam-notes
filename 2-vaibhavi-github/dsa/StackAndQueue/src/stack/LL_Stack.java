package stack;

// one end is closed
// Add delete at first position
public class LL_Stack {
	static class Node
	{
		int data;
		Node next;
		public Node(int data)
		{
			this.data = data;
			this.next = null; 
		}
	}
	Node head = null;
	
	public LL_Stack()
	{
		this.head = null;		
	}
	
	public boolean isEmpty()
	{
		if(head==null)
			return true;
		return false;
	}
	
	//push
	public void addFirst(int data)
	{
		Node newnode = new Node(data);
		if(isEmpty())
		{
			head = newnode;
		}
		else
		{
			newnode.next = head;
			head = newnode;
		}
		
		System.out.println("pushed!");
		
	}
	
	//push
	public int removeFirst()
	{
		int temp = head.data;
		if(isEmpty())
		{
			return 0;
		}
		head = head.next;
		System.out.println("popped !");
		return temp;
	}
	
	//push
	public void displayFirst()
	{
		if(head==null)
		{
			System.out.println("stack is empty");
		}
		else
		{
			System.out.println("Peeked value: " + head.data);
		}
		
			
	}
	

}
