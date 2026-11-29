
public class CircularQueue {
	private int arr[];
	private final int SIZE;
	private int front, rear;
	public CircularQueue() {
		SIZE = 5;
		arr = new int[SIZE];
		front = rear = -1;
	}
	public CircularQueue(int size) {
		SIZE = size;
		arr = new int[SIZE];
		front = rear = -1;
	}
	
	public void enqueue(int data) {
		if(isFull())
			System.out.println("Queue is full");
		else {
			//a. reposition rear
			rear = (rear + 1) % SIZE;
			//b. add data at rear index
			arr[rear] = data;
		}
	}
	
	public int dequeue() {
		int temp = -1;
		if(isEmpty())
			System.out.println("Queue is empty");
		else {
			temp = arr[(front + 1) % SIZE];
			//a. reposition front;
			front = (front + 1) % SIZE;
			// if queue is empty then move front and rear back to -1
			if(front == rear)
				front = rear = -1;
		}
		return temp;
	}
	
	public int peek() {
		int temp = -1;
		if(isEmpty())
			System.out.println("Queue is empty");
		else {
			//a. read data from front + 1 index
			temp = arr[(front + 1) % SIZE];
		}
		return temp;
	}
	
	
	public boolean isEmpty() {
		return front == rear && rear == -1;
	}
	
	public boolean isFull() {
		return (front == -1 && rear == SIZE-1) || (front == rear && rear != -1);
	}
}








