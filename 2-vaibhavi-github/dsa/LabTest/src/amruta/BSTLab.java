package amruta;

import java.util.Scanner;

public class BSTLab {

    // Node structure
    static class Node {
        int data;
        Node left, right;

        Node(int d) {
            data = d;
            left = right = null;
        }
    }

    static Node root = null;
    static Scanner sc = new Scanner(System.in);

    // 1. Insert
    static Node insert(Node root, int val) {
        if (root == null)
            return new Node(val);

        if (val < root.data)
            root.left = insert(root.left, val);
        else if (val > root.data)
            root.right = insert(root.right, val);

        return root;
    }

    // 2. Inorder
    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // 3. Preorder
    static void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // 4. Postorder
    static void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    // 5. Search
    static boolean search(Node root, int key) {
        if (root == null)
            return false;
        if (root.data == key)
            return true;
        if (key < root.data)
            return search(root.left, key);
        return search(root.right, key);
    }

    // 6. Find Min
    static int findMin(Node root) {
        while (root.left != null)
            root = root.left;
        return root.data;
    }

    // 7. Delete Node
    static Node delete(Node root, int key) {
        if (root == null)
            return null;

        if (key < root.data)
            root.left = delete(root.left, key);
        else if (key > root.data)
            root.right = delete(root.right, key);
        else {
            // case 1: no child
            if (root.left == null && root.right == null)
                return null;

            // case 2: one child
            if (root.left == null)
                return root.right;
            if (root.right == null)
                return root.left;

            // case 3: two children
            int min = findMin(root.right);
            root.data = min;
            root.right = delete(root.right, min);
        }
        return root;
    }

    // 8. Height of Tree
    static int height(Node root) {
        if (root == null)
            return -1;
        return Math.max(height(root.left), height(root.right)) + 1;
    }

    // 9. Count Nodes
    static int countNodes(Node root) {
        if (root == null)
            return 0;
        return countNodes(root.left) + countNodes(root.right) + 1;
    }

    // 10. Count Leaf Nodes
    static int countLeaf(Node root) {
        if (root == null)
            return 0;
        if (root.left == null && root.right == null)
            return 1;
        return countLeaf(root.left) + countLeaf(root.right);
    }

    // MAIN MENU
    public static void main(String[] args) {
        int ch, val;
        do {
            System.out.println(
              "\n1.Insert\n2.Inorder\n3.Preorder\n4.Postorder\n5.Search\n6.Delete\n7.Min\n8.Height\n9.Count Nodes\n10.Count Leaf\n0.Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter value: ");
                    val = sc.nextInt();
                    root = insert(root, val);
                    break;

                case 2:
                    inorder(root);
                    break;

                case 3:
                    preorder(root);
                    break;

                case 4:
                    postorder(root);
                    break;

                case 5:
                    System.out.print("Enter value: ");
                    val = sc.nextInt();
                    System.out.println(search(root, val) ? "Found" : "Not Found");
                    break;

                case 6:
                    System.out.print("Enter value: ");
                    val = sc.nextInt();
                    root = delete(root, val);
                    break;

                case 7:
                    if (root != null)
                        System.out.println("Min = " + findMin(root));
                    else
                        System.out.println("Tree Empty");
                    break;

                case 8:
                    System.out.println("Height = " + height(root));
                    break;

                case 9:
                    System.out.println("Total Nodes = " + countNodes(root));
                    break;

                case 10:
                    System.out.println("Leaf Nodes = " + countLeaf(root));
                    break;

                case 0:
                    System.out.println("Exit");
            }
        } while (ch != 0);
    }
}