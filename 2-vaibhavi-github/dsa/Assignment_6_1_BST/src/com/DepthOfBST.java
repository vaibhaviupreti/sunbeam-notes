package com;

//2: Find Level/Depth of a node in BST

public class DepthOfBST {

 static class Node {
     int data;
     Node left, right;

     Node(int data) { this.data = data; }
 }

 Node root;

 // BST Insert
 Node insert(Node root, int key) {
     if (root == null) return new Node(key);

     if (key < root.data) root.left = insert(root.left, key);
     else if (key > root.data) root.right = insert(root.right, key);

     return root;
 }

 // FIND LEVEL (Recursive)
 int findLevel(Node root, int key, int level) {
     if (root == null) return -1;

     if (root.data == key) return level;

     int left = findLevel(root.left, key, level + 1);
     if (left != -1) return left;

     return findLevel(root.right, key, level + 1);
 }

 public static void main(String[] args) {
	 DepthOfBST tree = new DepthOfBST();

     tree.root = tree.insert(tree.root, 50);
     tree.insert(tree.root, 30);
     tree.insert(tree.root, 70);
     tree.insert(tree.root, 20);
     tree.insert(tree.root, 40);
     tree.insert(tree.root, 60);

     int level = tree.findLevel(tree.root, 60, 1);
     System.out.println("Level of 60 = " + level);
 }
}
