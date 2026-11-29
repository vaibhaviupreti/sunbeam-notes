package Tree;

//public class TreeOperations {
import java.util.Scanner;

//----------------- Node Class -----------------
class Node {
 double data;
 Node left, right;

 Node(double d) {
     data = d;
     left = right = null;
 }
}

//----------------- BST Class -----------------
class BST {
 Node root;

 // Insert into BST
 public Node insert(Node root, double data) {
     if (root == null)
         return new Node(data);
     if (data < root.data)
         root.left = insert(root.left, data);
     else
         root.right = insert(root.right, data);
     return root;
 }

 // ---------------------- 1. Print all leaf nodes ----------------------
 public void printLeaf(Node root) {
     if (root == null) return;
     if (root.left == null && root.right == null)
         System.out.print(root.data + "  ");
     printLeaf(root.left);
     printLeaf(root.right);
 }

 // ---------------------- 2. Print all non-leaf nodes ----------------------
 public void printNonLeaf(Node root) {
     if (root == null) return;
     if (root.left != null || root.right != null)
         System.out.print(root.data + "  ");
     printNonLeaf(root.left);
     printNonLeaf(root.right);
 }

 // ---------------------- 3. Print all full nodes (2 children) ----------------------
 public int printFullNodes(Node root) {
     if (root == null) return 0;

     int count = 0;
     if (root.left != null && root.right != null) {
         System.out.print(root.data + "  ");
         count++;
     }

     count += printFullNodes(root.left);
     count += printFullNodes(root.right);

     return count;
 }

 // ---------------------- 4. Find parent of a node ----------------------
 public Node findParent(Node root, double val) {
     if (root == null) return null;
     if ((root.left != null && root.left.data == val) ||
         (root.right != null && root.right.data == val))
         return root;

     if (val < root.data)
         return findParent(root.left, val);
     else
         return findParent(root.right, val);
 }

 // ---------------------- 5. Print children of a node ----------------------
 public Node search(Node root, double val) {
     if (root == null) return null;
     if (root.data == val) return root;

     if (val < root.data)
         return search(root.left, val);
     else
         return search(root.right, val);
 }

 // ---------------------- 6. Print sibling pairs ----------------------
 public void printSiblingPairs(Node root) {
     if (root == null) return;

     if (root.left != null && root.right != null)
         System.out.println(root.left.data + "  <-->  " + root.right.data);

     printSiblingPairs(root.left);
     printSiblingPairs(root.right);
 }
}


//----------------- MAIN (Menu Driven) -----------------
public class TreeOperations {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     BST bst = new BST();

     // Given key values
     double[] arr = {3.2, 1.5, 6.3, 9.8, 2.1, 5.7, 4.5, 7.4, 1.0};

     // Create tree
     for (double v : arr)
         bst.root = bst.insert(bst.root, v);

     int choice;
     do {
         System.out.println("\n=========== MENU ===========");
         System.out.println("1. Print all leaf nodes");
         System.out.println("2. Print all non-leaf nodes");
         System.out.println("3. Count & Print all full nodes");
         System.out.println("4. Print parent of a node");
         System.out.println("5. Print children of a node");
         System.out.println("6. Print all sibling pairs");
         System.out.println("7. Exit");
         System.out.print("Enter your choice: ");
         choice = sc.nextInt();

         switch (choice) {
             case 1:
                 System.out.println("Leaf Nodes:");
                 bst.printLeaf(bst.root);
                 System.out.println();
                 break;

             case 2:
                 System.out.println("Non-Leaf Nodes:");
                 bst.printNonLeaf(bst.root);
                 System.out.println();
                 break;

             case 3:
                 System.out.println("Full Nodes (2 children):");
                 int count = bst.printFullNodes(bst.root);
                 System.out.println("\nTotal Full Nodes = " + count);
                 break;

             case 4:
                 System.out.print("Enter value: ");
                 double val1 = sc.nextDouble();
                 Node parent = bst.findParent(bst.root, val1);
                 if (parent != null)
                     System.out.println("Parent: " + parent.data);
                 else
                     System.out.println("Parent not found.");
                 break;

             case 5:
                 System.out.print("Enter value: ");
                 double val2 = sc.nextDouble();
                 Node node = bst.search(bst.root, val2);
                 if (node != null) {
                     System.out.println("Children:");
                     if (node.left != null)
                         System.out.println("Left: " + node.left.data);
                     if (node.right != null)
                         System.out.println("Right: " + node.right.data);
                     if (node.left == null && node.right == null)
                         System.out.println("This node has no children.");
                 } else {
                     System.out.println("Node not found.");
                 }
                 break;

             case 6:
                 System.out.println("Sibling Pairs:");
                 bst.printSiblingPairs(bst.root);
                 break;

             case 7:
                 System.out.println("Exiting...");
                 break;

             default:
                 System.out.println("Invalid Choice!");
         }

     } while (choice != 7);
 }
}
