
public class Heap {
	private int heapSize;
	
	public Heap(int size) {
		heapSize = size;
	}
	
	public void heapify(int arr[]) {
		// start from last parent
		for(int i = heapSize / 2 ; i >= 1 ; i--) {
			//3. adjust the position of parent
			int pi = i;
			int ci = pi * 2;	// left child index
			while(ci <= heapSize) {
				//3.1 find index of max child
				if((ci + 1) <= heapSize && arr[ci + 1] > arr[ci])
					ci = ci + 1;
				//3.2 if parent is already maximum than max child
				if(arr[pi] > arr[ci])
					break;
				//3.3. if parent is not maximum than max child, then swap
				int temp = arr[ci];
				arr[ci] = arr[pi];
				arr[pi] = temp;
				//3.4 update parent and child index
				pi = ci;
				ci = pi * 2;
			}
		}
	}
	
	public void deleteHeap(int arr[]) {
		// delete all elements of heap one by one
		for(int i = 1 ; i < arr.length ; i++) {
			//1. swap first and last element of heap
			int max = arr[1];
			arr[1] = arr[heapSize];
			arr[heapSize] = max;
			//2. decrease heap size by one
			heapSize--;
			//3. adjust the position of new root
			int pi = 1;
			int ci = pi * 2;	// left child index
			while(ci <= heapSize) {
				//3.1 find index of max child
				if((ci + 1) <= heapSize && arr[ci + 1] > arr[ci])
					ci = ci + 1;
				//3.2 if parent is already maximum than max child
				if(arr[pi] > arr[ci])
					break;
				//3.3. if parent is not maximum than max child, then swap
				int temp = arr[ci];
				arr[ci] = arr[pi];
				arr[pi] = temp;
				//3.4 update parent and child index
				pi = ci;
				ci = pi * 2;
			}
		}
	}
	
	public void heapSort(int arr[]) {
		//1. create heap
		heapify(arr);
		//2. delete heap
		deleteHeap(arr);
	}

}





