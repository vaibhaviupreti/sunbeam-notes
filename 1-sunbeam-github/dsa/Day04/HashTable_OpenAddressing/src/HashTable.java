import java.util.LinkedList;
import java.util.List;

public class HashTable {
	static class Entry{
		private int key;
		private String value;
		public Entry(int k, String v) {
			key = k;
			value = v;
		}
	}
	
	private int SIZE;
	private Entry arr[];
	
	public HashTable(int size) {
		SIZE = size;
		arr = new Entry[SIZE];
	}
	
	private int h(int k) {
		return k % SIZE;
	}
	
	private int h(int k, int i) {
		return (h(k) + i) % SIZE;
	}
	
	public void put(int key, String value) {
		//1. find corresponding slot
		int slot = h(key);
		int i = 1;
		
		//2. if key already exist, then update existing value or if collision is there handle it
		while(arr[slot] != null) {
			//2.1 if key exist
			if(key == arr[slot].key) {
				arr[slot].value = value;
				return;
			}
			
			//2.2 if key doesn't exist, then do probing
			slot = h(key,i++);
		}
			
		//3. add entry into linked list of slot
		arr[slot] = new Entry(key, value);
	}
	
	public String get(int key) {
		//1. find corresponding slot
		int slot = h(key);
		int i = 1;

		//2. if key already exist, then update existing value or if collision is there handle it
		while(arr[slot] != null) {
			//2.1 if key exist
			if(key == arr[slot].key) {
				return arr[slot].value;
			}

			//2.2 if key doesn't exist, then do probing
			slot = h(key,i++);
		}

		//3. if key doesn't exist
		return null;
	}
	
	public void remove(int key) {
		// TODO
	}
	
}

















