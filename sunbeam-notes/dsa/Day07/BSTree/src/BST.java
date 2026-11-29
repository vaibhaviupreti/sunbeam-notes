import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BST {
	static class Node{
		private int data;
		private Node left;
		private Node right;
		public Node(int value) {
			data = value;
			left = right = null;
		}
	}
	
	private Node root;
	public BST() {
		root = null;
	}
	
	public boolean isEmpty() {
		return root == null;
	}
	
	public void addNode(int value) {
		//1. create a newnode
		Node newnode = new Node(value);
		//2. if BST is empty then add newnode into root
		if(root == null)
			root = newnode;
		//3. if BST is not empty
		else {
			//3.1 create trav for traversal and start at root
			Node trav = root;
			while(true) {
				//3.2 if value is less than current node data
				if(value < trav.data) {
					//3.2.1 if left is empty then add newnode into left of current
					if(trav.left == null) {
						trav.left = newnode;
						break;
					}
					//3.2.2 if left is not empty then go one left side
					else
						trav = trav.left;
				}
				//3.3 if value is greater than current node data
				else {
					//3.3.1 if right is empty then add newnode into right of current
					if(trav.right == null) {
						trav.right = newnode;
						break;
					}
					//3.3.2 if right is not empty then go one right side
					else
						trav = trav.right;
				}
			}//3.4 repeat above two steps untill node is added into BST
		}
	}
	
	public void DFSTraversal() {
		//0. create stack to push nodes
		Stack<Node> st = new Stack<BST.Node>();
		//1. push root on a stack
		st.push(root);
		System.out.print("DFS Traversal : ");
		while(!st.isEmpty()) {
			//2. pop node from stack
			Node trav = st.pop();
			//3. visit popped node
			System.out.print(" " + trav.data);
			//4. if right exist then push it
			if(trav.right != null)
				st.push(trav.right);
			//5. if left exist then push it
			if(trav.left != null)
				st.push(trav.left);
		}//6. repeat above step till stack is not empty
		System.out.println("");
	}
	
	public void BFSTraversal() {
		//0. create queue to push nodes
		Queue<Node> q = new LinkedList<BST.Node>(); 
 		//1. push root on a queue
		q.offer(root);
		System.out.print("BFS Traversal : ");
		while(!q.isEmpty()) {
			//2. pop node from queue
			Node trav = q.poll();
			//3. visit popped node
			System.out.print(" " + trav.data);
			//4. if left exist then push it
			if(trav.left != null)
				q.offer(trav.left);
			//5. if right exist then push it
			if(trav.right != null)
				q.offer(trav.right);
		}//6. repeat above step till queue is not empty
		System.out.println("");
	}
	
	public int height(Node root) {
		//1. if tree is absent(empty tree) the n return -1
		if(root == null)
			return -1;
		//2. find height of left sub tree
		int hl = height(root.left);
		//3. find height if right sub tree
		int hr = height(root.right);
		//4. find max height
		int max = hl > hr ? hl : hr;
		//5. add one to max height and return
		return max + 1;
	}
	
	public int height() {
		return height(root);
	}
	
	public void deleteAll() {
		root = null;
	}
}

















