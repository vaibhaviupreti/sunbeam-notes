package com.sunbeam.entity;

public class DoublyCircularLinkedList {

    public static class Node {
        public Process data;
        public Node next, prev;

        public Node(Process p) {
            this.data = p;
            this.next = this.prev = null;
        }
    }

    private Node head;

    public Node getHead() {
        return head;
    }

    // Add in sorted order by arrival time
    public void addInSortedOrder(Process p) {
        Node newNode = new Node(p);

        if (head == null) {
            head = newNode;
            head.next = head.prev = head;
            return;
        }

        Node curr = head;

        do {
            if (p.getArrivalTime() < curr.data.getArrivalTime()) {
                Node prev = curr.prev;

                prev.next = newNode;
                newNode.prev = prev;

                newNode.next = curr;
                curr.prev = newNode;

                if (curr == head)
                    head = newNode;

                return;
            }
            curr = curr.next;
        } while (curr != head);

        // Insert at end
        Node last = head.prev;
        last.next = newNode;
        newNode.prev = last;

        newNode.next = head;
        head.prev = newNode;
    }

    // Delete process by PID
    public void deleteById(int pid) {
        if (head == null)
            return;

        Node curr = head;

        do {
            if (curr.data.getPid() == pid) {

                if (curr.next == curr) {
                    head = null;
                    return;
                }

                curr.prev.next = curr.next;
                curr.next.prev = curr.prev;

                if (curr == head)
                    head = curr.next;

                return;
            }

            curr = curr.next;

        } while (curr != head);
    }

    // Display all processes
    public void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node curr = head;

        do {
            System.out.println(curr.data);
            curr = curr.next;

        } while (curr != head);
    }
}
