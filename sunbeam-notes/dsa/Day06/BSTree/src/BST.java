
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
	
	private void preOrder(Node root) {
		//0. stop if root is null
		if(root == null)
			return;
		//1. visit root node
		System.out.print(" " + root.data);
		//2. go into left
		preOrder(root.left);
		//3. go into right
		preOrder(root.right);
	}
	
	// wrapper method
	public void preOrder() {
		System.out.print("Pre Order : ");
		preOrder(root);
		System.out.println("");
	}
	
	private void inOrder(Node root) {
		//0. stop if root is null
		if(root == null)
			return;
		//1. go into left
		inOrder(root.left);
		//2. visit root node
		System.out.print(" " + root.data);
		//3. go into right
		inOrder(root.right);
	}
	
	// wrapper method
	public void inOrder() {
		System.out.print("In Order : ");
		inOrder(root);
		System.out.println("");
	}
	
	private void postOrder(Node root) {
		//0. stop if root is null
		if(root == null)
			return;
		//1. go into left
		postOrder(root.left);
		//2. go into right
		postOrder(root.right);
		//3. visit root node
		System.out.print(" " + root.data);
	}
	
	// wrapper method
	public void postOrder() {
		System.out.print("Post Order : ");
		postOrder(root);
		System.out.println("");
	}
	
	public Node binarySearch(int key) {
		//1. create trav and start at root node
		Node trav = root;
		while(trav != null) {
			//2. if key is matching with current node then return its reference
			if(key == trav.data)
				return trav;
			//3. if key is less than current node data then search it into left sub tree
			else if(key < trav.data)
				trav = trav.left;
			//3. if key is greater than current node data then search it into right sub tree
			else
				trav = trav.right;
		}//5. repeat step 2 to 4 till leaf node
		//6. if key is not found then return null
		return null;
	}
	
	public void deleteNode(int key) {
		//1. search node to be deleted along with its parent
		Node trav = root, parent = null;
		while(trav != null) {
			if(key == trav.data)
				break;
			parent = trav;	
			if(key < trav.data)
				trav = trav.left;
			else
				trav = trav.right;
		}
		//2. if node is not found then return
		if(trav == null)
			return;
		//3. if node is found, delete it
		//3.1 node having 2 childs
		if(trav.left != null && trav.right != null) {
			//find predecessor
			Node pred = trav.left;
			parent = trav;
			while(pred.right != null) {
				parent = pred;
				pred = pred.right;
			}
			//replace data by predecessor's data
			trav.data = pred.data;
			// delete predecessor
			if(pred == parent.left)
				parent.left = pred.left;
			else if(pred == parent.right)
				parent.right = pred.left;
		}
		//3.2 node having sigle child (left child)
		else if(trav.right == null) {
			if(trav == root)				//a. root node
				root = trav.left;
			else if(trav == parent.left)	//b. parent's left child	
				parent.left = trav.left;
			else if(trav == parent.right)	//c. parent's right child
				parent.right = trav.left;
		}
		//3.3 node having single child (right child)
		else { //if(trav.left == null) {
			if(trav == root)				//a. root node
				root = trav.right;
			else if(trav == parent.left)	//b. parent's left child	
				parent.left = trav.right;
			else if(trav == parent.right)	//c. parent's right child
				parent.right = trav.right;
		}
	}
	
	public void deleteAll() {
		root = null;
	}
}

















