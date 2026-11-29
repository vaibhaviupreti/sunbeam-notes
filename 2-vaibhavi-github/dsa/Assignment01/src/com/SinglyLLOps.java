package com;

class SinglyLinkedList {

     class Node {
        int data;
        Node next;

        Node(int data) { this.data = data; }
    }

    Node head;

   void insertLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) temp = temp.next;

        temp.next = newNode;
    }

   void insertAfter(int key, int data) {
        Node temp = head;

        while (temp != null && temp.data != key) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Key not found!");
            return;
        }

        Node newNode = new Node(data);
        newNode.next = temp.next;
        temp.next = newNode;
    }

   void insertBefore(int key, int data) {

        if (head != null && head.data == key) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
            return;
        }

        Node prev = null, curr = head;

        while (curr != null && curr.data != key) {
            prev = curr;
            curr = curr.next;
        }

        if (curr == null) {
            System.out.println("Key not found!");
            return;
        }

        Node newNode = new Node(data);
        newNode.next = curr;
        prev.next = newNode;
    }
  
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.insertLast(10);
        list.insertLast(20);
        list.insertLast(30);
        list.insertLast(40);

        list.insertAfter(20, 99);   
        list.insertBefore(30, 77);  

        list.display();
    }
}
