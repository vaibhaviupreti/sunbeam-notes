package com.sunbeam.entity;

public class DoublyLinkedList {

    public static class Node {
        private Patient data;
        private Node prev, next;

        public Node(Patient data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;

    public DoublyLinkedList() {
        head = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // Add First
    public void addFirst(Patient p) {
        Node newNode = new Node(p);
        if (head != null) {
            newNode.next = head;
            head.prev = newNode;
        }
        head = newNode;
    }

    // Add Last
    public void addLast(Patient p) {
        Node newNode = new Node(p);
        if (head == null) {
            head = newNode;
            return;
        }
        Node trav = head;
        while (trav.next != null)
            trav = trav.next;

        trav.next = newNode;
        newNode.prev = trav;
    }

    // Delete First
    public Patient deleteFirst() {
        if (head == null)
            return null;

        Patient val = head.data;
        head = head.next;

        if (head != null)
            head.prev = null;

        return val;
    }

    // Delete by ID
    public boolean deleteById(int id) {
        Node trav = head;

        while (trav != null) {
            if (trav.data.getId() == id) {
                if (trav.prev != null)
                    trav.prev.next = trav.next;
                else
                    head = trav.next;

                if (trav.next != null)
                    trav.next.prev = trav.prev;

                return true;
            }
            trav = trav.next;
        }
        return false;
    }

    // Display
    public void display() {
        Node trav = head;
        while (trav != null) {
            System.out.println(trav.data);
            trav = trav.next;
        }
    }
}
