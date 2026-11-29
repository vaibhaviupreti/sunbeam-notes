package Tree;

class BinSearchTree{
	static class Node{
		private Node left,right;
		private int data;
		
		public Node(){
			left=null;
			right=null;
			data=0;
		}
		public Node(int val){
			left=null;
			right=null;
			data=val;
		}
	}
	private Node root;
	public BinSearchTree() {
		root=null;
	}
	public void add (int val)
	{
		Node newNode = new Node(val);
		if(root==null)
			root=newNode;
		else 
		{
			Node trav = root;
			while(true) {
				if (val<trav.data)
				{
					if (trav.left!=null)
						trav=trav.left;
					else //no child in left
						{trav.left=newNode;break;}
				}
				else if(val>=trav.data)
				{
					if (trav.right!=null)
						trav=trav.right;
					else //no child in left
						{trav.right=newNode;break;}
				}
			}
		}		
	}
}

public class BSTops {
	public static void main(String[] args) {
		BinSearchTree bst = new BinSearchTree();
		bst.add(10);
	}
}
