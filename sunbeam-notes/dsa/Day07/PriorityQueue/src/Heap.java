
public class Heap {
	private int arr[];
	private int heapSIZE;
	public Heap(int size) {
		arr = new int[size + 1];
		heapSIZE = 0;
	}
	
	public void addHeap(int value) {
		//1. increase size of heap by one
		heapSIZE++;
		//2. place new value at first empty location from left side
		arr[heapSIZE] = value;
		//3. adjust position of newly added value
		int ci = heapSIZE;
		int pi = ci / 2;
		while(pi >= 1) {
			//3.1 if parent is already maximum than child
			if(arr[pi] > arr[ci])
				break;
			//3.2 if parent is minimum than child then swap
			int temp = arr[pi];
			arr[pi] = arr[ci];
			arr[ci] = temp;
			//3.3 update parent and child index
			ci = pi;
			pi = ci / 2;
		}
	}
	
	public int deleteHeap() {
		//1. take back up of root element
		int max = arr[1];
		//2. place last element of heap at root position
		arr[1] = arr[heapSIZE];
		// decrease heap size by one
		heapSIZE--;
		//3. adjust position of new root
		int pi = 1;
		int ci = pi * 2;
		while(ci <= heapSIZE) {
			//3.1 find index of max child
			if((ci + 1) <= heapSIZE && arr[ci + 1] > arr[ci])
				ci = ci + 1;
			//3.2 if parent is already maximum than max child
			if(arr[pi] > arr[ci])
				break;
			//3.3 if parent is minimum than max child then swap
			int temp = arr[ci];
			arr[ci] = arr[pi];
			arr[pi] = temp;
			//3.4 update parent and child indices
			pi = ci;
			ci = pi * 2;
		}	
		
		//4. return value of deleted element
		return max;
	}
	
	public boolean isEmpty() {
		return heapSIZE == 0;
	}
	
	public boolean isFull() {
		return heapSIZE == arr.length-1;
	}
	
	public int getMax() {
		return arr[1];
	}

}















