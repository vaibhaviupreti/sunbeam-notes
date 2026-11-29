package linkedlist;

public class LinkedList {
	static class Node
	{
		int value;
		private Node next;
		public Node(int val)
		{
			value=val;
			next=null;
		}		
	}
	private Node head;
	private Node tail;
	
	public LinkedList()
	{
		head=tail=null;
	}
	
	public void addFirst(int val)
	{
		Node newnode = new Node(val);
		if(head==null)
		{
			head=tail=newnode;
			tail.next = head;
		}
		else {
			newnode.next=head;
			head=newnode;
			tail.next = head;
		}
	}
	
	public void addAtPos(int pos, int val){		
		Node newnode = new Node(val);
//		Case 1: empty list + pos must be 1
		if(head==null ) //&& pos!=1
		{
			if (pos != 1) {
	            System.out.println("Invalid position!");
	            return;
	        }
	        head = tail = newnode;
	        tail.next = head;
	        return;
		}
//		 // Case 2: list non empty insert at first
		else if(pos==1)
		{
			newnode.next = head;
	        head = newnode;
	        tail.next = head;   // maintain circular
	        return;
		}
		// Case 3: insert in middle or end
		else 
		{
			Node trav=head;
			for (int i=1 ; i<pos-1; i++)
			{
				trav=trav.next;
				 if (trav == head) {   
			            System.out.println("Invalid position!");
			            return;
			        }
			}
			newnode.next=trav.next;
			trav.next=newnode;
			
			  if (trav == tail) {
			        tail = newnode;
			    }
			  tail.next=head;
		}
	}
	
	public void deleteAtPos(int pos){		
	 //Case 1: empty list
		if(head==null ) 
		{
			System.out.println("Nothing's to delete");
	        return;        
		}
	 // Case 2: list non empty 
		else if(pos==1)
		{
			deleteFirst();
			return;
		}
		// Case 3: delete middle 
		else 
		{
			Node trav=head;
			for (int i=1 ; i<pos-1 ; i++)
			{
				trav=trav.next;
				 if (trav == head) {   
			            System.out.println("Invalid position!");
			            return;
			        }
			}
			 if (trav.next == head) {
			        System.out.println("Invalid position!");
			        return;
			    }

			    // Case 4: deleting last node
			    if (trav.next == tail) {
			        tail = trav;
			    }
			trav.next=trav.next.next;
		}
	}	
	
	public void addLast(int val)
	{
		Node newnode = new Node(val);
		if(head==null)
		{
			head=tail=newnode;
			tail.next = head; 
		}
		else {
			tail.next=newnode;
			tail=newnode;
			tail.next = head; 
		}
	}
	
	public void deleteFirst()
	{
		if(head==null)
		{
			return;
		}
		else if(head==tail) //head.next==null
		{
			head=tail=null; return;
		}
		else
		{
			head=head.next; tail.next=head;
		}
		
	}
	
	public void deleteLast() {
		if(head==null)
		{
			return;
		}
		else if(head==tail){ //head.next==head
			head=tail=null; return;
		}else
		{
			Node trav = head;
			while(trav.next!=tail)
			{
				trav=trav.next;
			}
			tail=trav;
			tail.next=head;
		}
		
	}
	
	public void display()
	{
		//display all elements
		if (head==null)
		{
			System.out.println("nothing to print..");
			return;
		}	
		Node trav = head;
		System.out.println("----------------------------");
		System.out.print("value: ");
		do
		{
			System.out.print(" "+ trav.value);
			trav=trav.next;
		}while(trav!=head);	
		System.out.println("");
		System.out.println("-----------------------------");
	}
	
//	search(int key)
//	update,reverse

}
