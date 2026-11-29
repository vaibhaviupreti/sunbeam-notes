package com;
//1: BST with recursive insert, delete, search

public class RecursionBST {

    static class Node {
        int data;
        Node left, right;

        Node(int data) { this.data = data; }
    }

    Node root;

    // INSERT (Recursive)
    Node insert(Node root, int key) {
        if (root == null) return new Node(key);

        if (key < root.data) root.left = insert(root.left, key);
        else if (key > root.data) root.right = insert(root.right, key);

        return root;
    }

    // SEARCH (Recursive)
    Node search(Node root, int key) {
        if (root == null || root.data == key) return root;

        if (key < root.data) return search(root.left, key);
        return search(root.right, key);
    }

    // DELETE (Recursive)
    Node delete(Node root, int key) {
        if (root == null) return null;

        if (key < root.data) {
            root.left = delete(root.left, key);
        }
        else if (key > root.data) {
            root.right = delete(root.right, key);
        }
        else { // Key Found
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            Node successor = findMin(root.right);
            root.data = successor.data;
            root.right = delete(root.right, successor.data);
        }
        return root;
    }

    Node findMin(Node root) {
        while (root.left != null) root = root.left;
        return root;
    }

    public static void main(String[] args) {
    	RecursionBST tree = new RecursionBST();

        tree.root = tree.insert(tree.root, 50);
        tree.insert(tree.root, 30);
        tree.insert(tree.root, 70);
        tree.insert(tree.root, 20);
        tree.insert(tree.root, 40);

        // Search
        System.out.println(tree.search(tree.root, 40) != null ? "Found" : "Not Found");

        // Delete
        tree.root = tree.delete(tree.root, 30);
        System.out.println("Node 30 deleted.");
    }
}
