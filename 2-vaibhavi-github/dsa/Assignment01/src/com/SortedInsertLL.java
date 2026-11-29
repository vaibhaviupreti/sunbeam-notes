package com;

class SortedLinkedList {

    class Node {
        int data;
        Node next;

        Node(int data) { this.data = data; }
    }

    Node head;

 void insertSorted(int data) {

        Node newNode = new Node(data);

        // Case 1: Empty list or insert at beginning
        if (head == null || data < head.data) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node temp = head;

        // Move until correct position found
        while (temp.next != null && temp.next.data < data) {
            temp = temp.next;
        }

        // Insert node
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Display list
    void display() {
        Node t = head;
        while (t != null) {
            System.out.print(t.data + " -> ");
            t = t.next;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        SortedLinkedList list = new SortedLinkedList();

        list.insertSorted(40);
        list.insertSorted(10);
        list.insertSorted(30);
        list.insertSorted(20);
        list.insertSorted(50);

        list.display();
    }
}
