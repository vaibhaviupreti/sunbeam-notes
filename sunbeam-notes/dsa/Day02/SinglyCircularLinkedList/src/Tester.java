
public class Tester {

	public static void main(String[] args) {
		
		LinkedList l = new LinkedList();
		
		l.addFirst(30);
		l.addFirst(40);
		l.addLast(20);
		l.addLast(10);
		
		l.deleteFirst();
		l.deleteLast();		
		
		l.display();
		
		l.deleteAll();	

	}

}
