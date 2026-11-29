
public class PriorityQueue {
	private Heap h;
	private int SIZE;
	public PriorityQueue(int size) {
		SIZE = size;
		h = new Heap(size);
	}
	
	public void push(int value) {
		if(isFull())
			System.out.println("Queue is full");
		else
			h.addHeap(value);
	}
	public int pop() {
		int temp = -1;
		if(isEmpty())
			System.out.println("Queue is empty");
		else
			temp = h.deleteHeap();
		return temp;
	}
	public int peek() {
		int temp = -1;
		if(isEmpty())
			System.out.println("Queue is empty");
		else
			temp = h.getMax();
		return temp;
	}
	
	public boolean isEmpty() {
		return h.isEmpty();
	}
	
	public boolean isFull() {
		return h.isFull();
	}
}




