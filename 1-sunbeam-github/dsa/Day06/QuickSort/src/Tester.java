import java.util.Arrays;

public class Tester {
	
	public static void quickSort(int arr[], int left, int right) {
		//0. stop if parition is invalid or has single element
		if(left >= right)
			return;
		//1. select pivot element - arr[left]
		//int pivot = arr[left];
		//2/3. arrange smaller elements on left side and larger elements on right side of the pivot
		int i = left, j = right;
		while(i < j) {
			//a. find element greater than pivot from left side
			for(  ; i <= right && arr[i] <= arr[left] ; i++);
			//b. find element smaller and equal than pivot from right side
			for(  ; arr[j] > arr[left] ; j--);
			//c. if i and j are not crossed then swap both
			if(i < j) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
		}
		//d. if i and j are crossed, then swap pivot and jth element
		int temp = arr[left];
		arr[left] = arr[j];
		arr[j] = temp;
		//4. sort left and right of pivot individually
		quickSort(arr, left, j-1);
		quickSort(arr, j+1, right);
	}

	public static void main(String[] args) {
		int arr[] = {66, 33, 99, 11, 77, 22, 55, 66, 88};
		
		System.out.println("Array before sort : " + Arrays.toString(arr));

		quickSort(arr, 0, arr.length-1);
		
		System.out.println("Array after sort : " + Arrays.toString(arr));
	}

}
