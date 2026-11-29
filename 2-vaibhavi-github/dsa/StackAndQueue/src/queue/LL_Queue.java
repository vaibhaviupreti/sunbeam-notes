package queue;

public class LL_Queue {	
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
		
		public LL_Queue ()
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
		public int removeLast()
		{
			int temp = head.data;
			
			Node trav = head;
			
			if(isEmpty())
				return 0;
			else if(trav.next==null)
			{
				head=null;
			}
			else
			{
				while(trav.next.next!=null)
				{
					trav=trav.next;
				}
				trav.next=null;
			}
			
			return temp;
		}
		
		//push
		public void display()
		{
			Node trav = head;
			if(head==null)
			{
				System.out.println("queue is empty");
			}
			else
			{
				while(trav.next!=null)
				{
					trav=trav.next;
				}
				
				System.out.println("Peeked value: " + trav.data);
			}
			
				
		}
		

	

}
