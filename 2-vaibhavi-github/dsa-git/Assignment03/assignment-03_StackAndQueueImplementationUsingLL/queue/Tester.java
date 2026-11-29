package queue;

public class Tester {
	public static void main(String[] args) {
		System.out.println("LL Implementation of queue");
		System.out.println("___________________________");
		
		LL_Queue queue = new LL_Queue();
		queue.display();
		queue.addFirst(100);
		queue.addFirst(200);
		int data1=queue.removeLast();
		System.out.println("removed: "+data1);
		int data2=queue.removeLast();
		System.out.println("removed: "+data2);
		queue.display();
		
	}
}
