package com;


public class EmpLinkedList {
	static class Node
	{
		Node next;
		Employee value;
		public Node(Employee emp)
		{
			value = emp;
			next = null;
		}
	}
	Node head = null;
//	add new employee in the end
	public void addEmpNode(Employee emp)
	{
		//make new emp node
		Node newnode = new Node(emp);
		//check list = empty: add 
		if (head==null)
		{
			head = newnode;
		}			
		//check single element
		else if(head.next==null)
		{
			head.next = newnode;
		}			
		//check multiple nodes
		else
		{
			Node trav = head;
			while(trav.next!=null)
			{
				trav = trav.next;
			}
			trav.next = newnode;
		}
	}
	
//	display all emp nodes
	public void display() 
	{
		Node trav = head;
		System.out.println("List : ");
		while(trav!= null)
		{
			System.out.print(" " + trav.value.getEmpName());
			trav = trav.next;
		}
		System.out.println(" ");
	}
	
//	search employee by name
	public Employee searchByName(String name)
	{
		if(head==null)
		{
			return null;
		}else
		{
			Node trav = head;
			while (trav!=null)
			{					
				if(trav.value.getEmpName().equals(name))
				{
					return trav.value;
				}
				trav = trav.next;
			}	
		}
		
		return null;
	}
	
//	delete employee by eid
	public void deleteById(int ID)
	{
		if(head==null){return;}
		else if(head.next==null)
		{
			head= null;
		}
		else
		{
			Node trav = head;
			while (trav.next!=null)
			{					
				if(trav.next.value.getEmpID()==ID)
				{
					trav.next = trav.next.next;
					return;
				}
				trav = trav.next;
			}	
		}		
		return;
	}
//	update employee salary
	public Employee updateSalary(double sal, int ID)
	{
		if(head==null)
		{
			System.out.println("no records");
			return null;
		}
			Node trav = head;
			while (trav!=null)
			{					
				if(trav.value.getEmpID()==ID)
				{
					//update salary
					trav.value.setSalary(sal);
					return trav.value;					
				}
				trav = trav.next;
			}	
			return null;
	}
	
//	sort employees by salary
	
}
	

