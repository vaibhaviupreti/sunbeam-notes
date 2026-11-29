package com;

class Node {
    int data;
    Node left, right;

    Node(int d) {
        data = d;
        left = right = null;
    }
}

public class SuccessorNodeBST {

    // inorder successor
    public static Node inorderSuccessor(Node root, Node target) {
        Node successor = null;

        while (root != null) {
            if (target.data < root.data) {
                successor = root;   // possible successor
                root = root.left;   // go left to find closer one
            }
            else if (target.data > root.data) {
                root = root.right;  // go right
            }
            else {
                // Case 2: Node has right subtree → smallest in right subtree
                if (root.right != null) {
                    successor = findMin(root.right);
                }
                break;
            }
        }
        return successor;
    }

    // Find minimum node (leftmost)
    public static Node findMin(Node root) {
        while (root.left != null)
            root = root.left;
        return root;
    }

    // Insert node in BST
    public static Node insert(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) root.left = insert(root.left, data);
        else root.right = insert(root.right, data);
        return root;
    }

    public static void main(String[] args) {
        Node root = null;
        root = insert(root, 20);
        root = insert(root, 8);
        root = insert(root, 22);
        root = insert(root, 4);
        root = insert(root, 12);
        root = insert(root, 10);
        root = insert(root, 14);

        Node target = root.left.right.left;  // value = 10

        Node suc = inorderSuccessor(root, target);

        if (suc != null)
            System.out.println("Successor of " + target.data + " is: " + suc.data);
        else
            System.out.println("No Successor");
    }
}
