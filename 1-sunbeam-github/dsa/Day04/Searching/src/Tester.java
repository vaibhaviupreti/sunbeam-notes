
public class Tester {
	public static int linearSearch(int arr[], int key) {
		//1. traverse array from 0 to N-1 index
		for(int i = 0 ; i < arr.length ; i++) {
			//2. compare key with current element of array
			if(key == arr[i])
				// if key is matching
				return i;
		}
		//3. if key is not matching
		return -1;
	}
	
	public static int binarySearch(int arr[], int key) {
		//1. decide left and right of array
		int left = 0, right = arr.length-1, mid;
		//2. search key till have valid partition
		while(left <= right) {
			//3. find middle element(index) of the array
			mid = (left + right) / 2;
			//4. compare key with middle element
			//4.1 if key is matching
			if(key == arr[mid])
				return mid;
			//4.2 if key is less than middle element
			else if(key < arr[mid])
				right = mid - 1;
			//4.3 if key is greater than middle element
			else
				left = mid + 1;
		}
		//5. if key is not matching
		return -1;
	}
	
	public static int binarySearch(int arr[], int key, int left, int right) {
		//0. stop if partition is invalid
		if(left > right)
			return -1;
		//1. find middle element of array
		int mid = (left + right) / 2;
		//2. compare key with middle element
		//2.1 if key is matching
		if(key == arr[mid])
			return mid;
		//2.2 if key is less than middle element
		else if(key < arr[mid])
			return binarySearch(arr, key, left, mid - 1);
		//2.3 if key is greater than middle element
		else
			return binarySearch(arr, key, mid + 1, right);
	}

	public static void main(String[] args) {
		int arr[] = {11, 22, 33, 44, 55, 66, 77, 88, 99};
		
		int index = binarySearch(arr, 25);
		if(index != -1)
			System.out.println("Key is found at index : " + index);
		else
			System.out.println("Key is not found");
	}

}













