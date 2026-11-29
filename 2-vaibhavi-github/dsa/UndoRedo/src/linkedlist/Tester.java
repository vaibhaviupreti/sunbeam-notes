package linkedlist;
import java.util.Scanner;
import stack.OperationStack;

public class Tester {
	static Scanner sc = new Scanner(System.in);
	
//	classes
	public static class DataSet{
		String operation;
		int pos;
		int value;
		
		public DataSet(String op)
		{
			operation=op;
			pos=0;
			value= 0;
		}
		
		public DataSet(String op,int val)
		{
			operation=op;
			pos=0;
			value= val;
		}
		
		public DataSet(String op,int p,int val)
		{
			operation=op;
			pos=p;
			value= val;
		}
	}	
	
//	methods
	static int menuList(){	
		System.out.println();
		System.out.println("Make a choice:");
		System.out.println("1. Add an value at first.");
		System.out.println("2. Add an value at rear.");
		System.out.println("3. Add an value at some position.");		
		System.out.println("4. Delete a value from front");
		System.out.println("5. Delete a value from rear.");
		System.out.println("6. Delete a value from a position");
		System.out.println("7. Undo previous operation.");
		System.out.println("8. Redo previous operation.");
		System.out.println("9. Display all values.");
		int choice = sc.nextInt();
		return choice;		
	}
	
	static void displayObj(DataSet peekedData)
	{
		System.out.println("data: " + peekedData.operation + " " + peekedData.pos+ " " + peekedData.value);
	}
	
	static void performOperation(DataSet ds)
	{
//		todo later
	}
	
	public static void main(String[] args) {
        //Linked list data structure to save data 
		LinkedList obj = new LinkedList();
		//Two instances of stack: for undo and redo:
		OperationStack undo = new OperationStack();
		OperationStack redo = new OperationStack();
		
		while(true)
		{
			int choice = menuList();
			System.out.println("User's choice: "+ choice);
			
			switch (choice) {
			   case 1:
			   {
				    System.out.print("Enter value: ");
		            int data = sc.nextInt();
		            //operation call
		            obj.addFirst(data);
		            //making object - type:data-set
		            DataSet dataset = new DataSet("addFirst", data);
		            // push to undo stack:
		            undo.push(dataset);
		            DataSet peeked = undo.peek();
		            displayObj(peeked);
			   }
			   break;

		        case 2:
		            System.out.print("Enter value: ");
		            obj.addLast(sc.nextInt());
		            break;
		            
		        case 3:
		            System.out.print("Enter position: ");
		            int pos = sc.nextInt();
		            System.out.print("Enter value: ");
		            int val = sc.nextInt();
		            obj.addAtPos(pos, val);
		            break;
//		        ---------------------------------------------------------

		        case 4:
//		            delete from front
		        {
		        	 obj.deleteFirst();
			            //making object - type:data-set
			            DataSet dataset = new DataSet("deleteFirst");
			            // push to undo stack:
			            undo.push(dataset);
			            DataSet peeked = undo.peek();
			            displayObj(peeked);
		        }
		            break;
		            
		        case 5:
//		        	delete from rear
		            obj.deleteLast();
		            break;
		            
		        case 6:
//		        	delete from position
		            System.out.print("Enter position to delete: ");
		            obj.deleteAtPos(sc.nextInt());
		            break;
//				--------------------------------------------------
		       

		        case 7:
//		          undo
		        {
//		        	Peeked from undo
		        	DataSet peeked =  undo.peek();
		        	displayObj(peeked);
		        	
//		        	perform that operation: this will be opposite to the previous opn
		        	
		        	
//		        	pushed to redo
		        	redo.push(peeked);
		        	
//		        	peeked from redo
		        	DataSet peeked2 = redo.peek();
		        	displayObj(peeked2);
		        	
//		        	undo : top--
		        	DataSet ds = undo.pop();
		        	
		        	switch (ds.operation) {
		    		case "addFirst": {
		    			 obj.deleteFirst();
		    			 obj.display();
		    			 System.out.println("1");
		    		}
		    		break;
		    		
		    		case "deleteFirst": {
		    			 obj.addFirst(ds.value);
		    			 obj.display();
		    			 System.out.println("1");
		    		}
		    		break;
		    		
		    		default:
		    			System.out.println("operation not found..");
		    		}
		        	 obj.display();
		        	 System.out.println("2");
		        	
//		        	performOperation(ds); //to be implement later...
		        }
		        obj.display();
		        System.out.println("3");
		        break;
		            
		        case 8:
//			          redo
			        {
//			        	1 Peeked from redo
			        	DataSet peeked =  redo.peek();
			        	displayObj(peeked);
			        	
//			        	perform that operation: list will look like old list
			        	
//			        	redo : top--
			        	DataSet ds = redo.pop();
			        	
			        	switch (ds.operation) {
			    		case "addFirst": {
			    			 obj.addFirst(ds.value);
			    			 obj.display();
			    			 System.out.println("1");
			    		}
			    		break;
			    		
			    		case "deleteFirst": {
			    			 obj.deleteFirst();
			    			 obj.display();
			    			 System.out.println("1");
			    		}
			    		break;
			    		
			    		default:
			    			System.out.println("operation not found..");
			    		}

//			        	pushed to undo: every operation is pushed to undo
			        	undo.push(peeked);
			        }
			        obj.display();
			        break;         
//		        -------------------------------------------------------
		            
		        case 9:
		            obj.display();
		            break;

		        case 0:
		            System.exit(0);
		            break;
		            
		        default:
		            System.out.println("Invalid choice");
			}
		}
	}
}
