package com;
public class LinkedListOpn {
	
	static class Node{
		private int data;
		private Node next;
		public Node (int value)
		{
			data=value;
			next=null;
		}
	}
	
	private Node head;
	
	public LinkedListOpn()
	{
		head=null;
	}
	
	public boolean isEmpty()
	{
		return head==null;
	}
	
//	Method: Adding nodes
	public void addAtFirst(int value)
	{
		Node newnode = new Node(value);
		
		if(head==null)
		{
			head= newnode;
		}else
		{
			newnode.next = head;
			head=newnode;
		}
	}
	
	public void addAtPos(int pos, int val)
	{
		Node newnode = new Node(val);
//		empty LL
		if(head==null)
		{
			head=newnode;
		}
		else if (pos<1) {
			newnode.next = head;
			head = newnode;
		}
		else
		{
			Node trav = head;
			for(int i = 1 ; i<pos-1 && trav.next!=null ; i++)
			{
//				if(trav.next!=null)
					trav = trav.next;
			}
			newnode.next = trav.next;
			trav.next = newnode;						
		}
	}
	
	public void addAtEnd(int value)
	{
		Node newnode = new Node(value);
		if (head == null)
		{
			head = newnode;
		}
		else
		{
		Node trav = head;
		
		while(trav.next!=null)
		{
			trav=trav.next;
		}
		trav.next = newnode;
		}
		
	}
	
//	Method: Adding nodes
	public void deleteFromFirst()
	{
		//no node
		if (head==null)
		{
			return;
		}
		//only 1 node
		else if(head.next==null)
		{
			head = null;
		}
		else
		{
			head = head.next;
		}
		// multiple nodes
	}
	
	public void deleteFromPos(int pos)
	{
		if (head==null)
			return;
		else if (pos<1)
		{
			return;
		}else if(pos==1)
		{
			head = head.next;
		}else
		{
			Node trav = head;
			for(int i=1;i<pos-1 && trav.next==null;i++)
			{
				trav=trav.next;
			}
			if(trav.next==null)
				return;
			else {
				trav.next=trav.next.next;
			}
		}
		
	}
	
	public void deleteFromEnd()
	{
		//it is the end
		if(head==null)
			return;
		else if(head.next == null)
		{
			head = null;
		}
		else 
		{
			Node trav = head;
			while(trav.next.next!=null)
				trav=trav.next;	
			trav.next=null;
		}
		
	}
	
	public void deleteAll()
	{
		head=null;
	}
	
	public void display()
	{
		Node trav = head;
		System.out.println("List: ");
		while(trav!= null)
		{
			System.out.print(" " + trav.data);
			trav = trav.next;
		}
		System.out.println(" ");
	}
	
}
