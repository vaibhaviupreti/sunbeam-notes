package DCLL;

import java.util.Scanner;

//------------------- Task Node --------------------
class TaskNode {
    String taskId;
    String taskName;
    TaskNode next, prev;

    TaskNode(String id, String name) {
        taskId = id;
        taskName = name;
        next = prev = null;
    }
}

//------------------- Task Scheduler (DCLL) --------------------
class TaskScheduler {

    private TaskNode head;

    // constructor — dummy head node
    public TaskScheduler() {
        head = new TaskNode("HEAD", "HEAD");
        head.next = head;
        head.prev = head;
    }

    // ---------------------------------------------
    // Check if TaskID already exists
    // ---------------------------------------------
    public boolean exists(String id) {
        TaskNode temp = head.next;

        while (temp != head) {
            if (temp.taskId.equals(id))
                return true;
            temp = temp.next;
        }
        return false;
    }

    // ---------------------------------------------
    // Count total tasks
    // ---------------------------------------------
    public int countTasks() {
        int count = 0;
        TaskNode temp = head.next;

        while (temp != head) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    // ---------------------------------------------
    // 1. Add Task at Specific Position
    // ---------------------------------------------
    public void addTaskAtPosition(int pos, String id, String name) {

        // Duplicate check
        if (exists(id)) {
            System.out.println("❌ Task ID already exists. Duplicate not allowed!");
            return;
        }

        int total = countTasks();

        if (pos < 1 || pos > total + 1) {
            System.out.println("❌ Invalid Position!");
            return;
        }

        TaskNode newNode = new TaskNode(id, name);

        // Traverse to node BEFORE pos
        TaskNode temp = head;
        for (int i = 1; i < pos; i++) {
            temp = temp.next;
        }

        // Insert
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;

        System.out.println("✔ Task Added Successfully at Position: " + pos);
    }

    // ---------------------------------------------
    // 2. Add Task at END (default)
    // ---------------------------------------------
    public void addTaskAtEnd(String id, String name) {

        // Duplicate check
        if (exists(id)) {
            System.out.println("❌ Task ID already exists. Duplicate not allowed!");
            return;
        }

        TaskNode newNode = new TaskNode(id, name);

        // Insert before head (end)
        TaskNode last = head.prev;

        newNode.next = head;
        newNode.prev = last;
        last.next = newNode;
        head.prev = newNode;

        System.out.println("✔ Task Added at End Successfully.");
    }

    // ---------------------------------------------
    // 3. Delete Task at Position
    // ---------------------------------------------
    public void deleteTaskAtPosition(int pos) {
        int total = countTasks();

        if (pos < 1 || pos > total) {
            System.out.println("❌ Invalid Position!");
            return;
        }

        TaskNode temp = head.next;
        for (int i = 1; i < pos; i++) {
            temp = temp.next;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;

        System.out.println("✔ Deleted Task: " + temp.taskId + " - " + temp.taskName);
    }

    // ---------------------------------------------
    // 4. Display Forward
    // ---------------------------------------------
    public void displayForward() {
        TaskNode temp = head.next;

        if (temp == head) {
            System.out.println("List Empty!");
            return;
        }

        System.out.println("\n---- Tasks (Forward) ----");
        while (temp != head) {
            System.out.println("ID: " + temp.taskId + " | Name: " + temp.taskName);
            temp = temp.next;
        }
    }

    // ---------------------------------------------
    // 5. Display Backward
    // ---------------------------------------------
    public void displayBackward() {
        TaskNode temp = head.prev;

        if (temp == head) {
            System.out.println("List Empty!");
            return;
        }

        System.out.println("\n---- Tasks (Backward) ----");
        while (temp != head) {
            System.out.println("ID: " + temp.taskId + " | Name: " + temp.taskName);
            temp = temp.prev;
        }
    }

    // ---------------------------------------------
    // 6. Search Task by ID
    // ---------------------------------------------
    public TaskNode searchTaskById(String id) {
        TaskNode temp = head.next;

        while (temp != head) {
            if (temp.taskId.equals(id))
                return temp;
            temp = temp.next;
        }
        return null;
    }
}

//------------------------- MAIN CLASS -------------------------
public class LinkedListOp {   // ← your required name
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskScheduler ts = new TaskScheduler();
        int choice;

        do {
            System.out.println("\n====== TASK SCHEDULER MENU ======");
            System.out.println("1. Add Task at Specific Position");
            System.out.println("2. Add Task at END (default)");
            System.out.println("3. Delete Task at Position");
            System.out.println("4. Display Forward");
            System.out.println("5. Display Backward");
            System.out.println("6. Search Task by ID");
            System.out.println("7. Count Total Tasks");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    int total = ts.countTasks();
                    System.out.println("Current Tasks: " + total);
                    System.out.println("Valid Position: 1 to " + (total + 1));

                    System.out.print("Enter Position: ");
                    int pos = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Task ID: ");
                    String pid = sc.nextLine();

                    System.out.print("Enter Task Name: ");
                    String pname = sc.nextLine();

                    ts.addTaskAtPosition(pos, pid, pname);
                    break;

                case 2:
                    System.out.print("Enter Task ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Task Name: ");
                    String name = sc.nextLine();

                    ts.addTaskAtEnd(id, name);
                    break;

                case 3:
                    System.out.print("Enter Position to Delete: ");
                    int dpos = sc.nextInt();
                    sc.nextLine();
                    ts.deleteTaskAtPosition(dpos);
                    break;

                case 4:
                    ts.displayForward();
                    break;

                case 5:
                    ts.displayBackward();
                    break;

                case 6:
                    System.out.print("Enter Task ID to Search: ");
                    String sid = sc.nextLine();
                    TaskNode found = ts.searchTaskById(sid);

                    if (found != null)
                        System.out.println("✔ Found: " + found.taskId + " - " + found.taskName);
                    else
                        System.out.println("❌ Task Not Found.");
                    break;

                case 7:
                    System.out.println("Total Tasks: " + ts.countTasks());
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
