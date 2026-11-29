
public class LinkedList {
	static class Node{
		private int data;
		private Node next;
		public Node(int value) {
			data = value;
			next = null;
		}
	}
	
	private Node head;
	
	public LinkedList() {
		head = null;
	}
	
	public boolean isEmpty() {
		return head == null;
	}
	
	public void addFirst(int value) {
		//1. create a newnode with given data
		Node newnode = new Node(value);
		//2. add first node into next of newnode
		newnode.next = head;
		//3. move head on newnode
		head = newnode;
	}
	
	public void addLast(int value) {
		//1. create a newnode
		Node newnode = new Node(value);
		//2. if list is empty, then add newnode into head itself
		if(head == null)
			head = newnode;
		//3. if list is not empty
		else {
			//a. traverse till last node
			Node trav = head;
			while(trav.next != null)
				trav = trav.next;
			//b. add newnode into next of last node
			trav.next = newnode;
		}
	}
	
	public void addPosition(int value, int pos) {
		//1. create a newnode
		Node newnode = new Node(value);
		//2. if list is empty then add newnode into head itself
		if(head == null)
			head = newnode;
		// special case 1 : pos <= 1
		else if(pos <= 1) {
			newnode.next = head;
			head = newnode;
		}
		//3. if list is not empty
		else {
			//a. traverse till pos - 1 node
			Node trav = head;
										// special case 2 : pos > size + 1
			for(int i = 1 ; i < pos - 1 && trav.next != null; i++)
				trav = trav.next;
			//b. add pos node into next of newnode
			newnode.next = trav.next;
			//c. add newnode into next of pos -1 node
			trav.next = newnode;
		}
	}
	
	public void display() {
		//1. create trav and start at first node
		Node trav = head;
		System.out.print("List : ");
		while(trav != null) {
			//2. visit current node
			System.out.print(" " + trav.data);
			//3. go on next node
			trav = trav.next;
		}//4. repeat step 2 and 3 for every node
		System.out.println("");
	}
	
	public void deleteFirst() {
		//1. if list is empty then return
		if(head == null)
			return;
		//2. if list is not empty, then move head on second node
		head = head.next;
	}
	
	public void deleteLast() {
		//1. if list is empty then return
		if(head == null)
			return;
		//2. if list has single node, then it
		else if(head.next == null)
			head = null;
		//3. if list has multiple nodes
		else {
			//a. traverse till second last node
			Node trav = head;
			while(trav.next.next != null)
				trav = trav.next;
			//b. add null into next of second last node
			trav.next = null;
		}
	}
	
	public void deletePosition(int pos) {
		//1. if list is empty then return
		if(head == null)
			return;
		// special case 1 : pos <= 1
		else if(pos == 1)
			head = head.next;
		else if(pos < 1)
			return;
		//2. if list is not empty
		else {
			//a. traverse till pos - 1 node
			Node trav = head;
			for(int i = 1 ; i < pos - 1 && trav.next != null; i++)
				trav = trav.next;
			if(trav.next == null)
				return;
			//b. add pos + 1 node into next of pos - 1 node
			trav.next = trav.next.next;
		}
	}
	
	public void deleteAll() {
		head = null;
	}
}

















