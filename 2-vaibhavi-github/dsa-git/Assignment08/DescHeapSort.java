package com;

public class DescHeapSort {

    public static void heapSort(int arr[]) {
        int n = arr.length;

        // Build max heap
        for (int i = n/2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        // Remove max element and rebuild heap
        for (int i = n - 1; i >= 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    public static void heapify(int arr[], int n, int i) {
        int largest = i;
        int left = 2*i + 1;
        int right = 2*i + 2;

        if (left < n && arr[left] > arr[largest])
            largest = left;
        if (right < n && arr[right] > arr[largest])
            largest = right;

        if (largest != i) {
            int t = arr[i];
            arr[i] = arr[largest];
            arr[largest] = t;
            heapify(arr, n, largest);
        }
    }

    public static void main(String[] args) {
        int arr[] = {20, 5, 15, 22, 9};

        heapSort(arr);

        System.out.println("Descending Order:");
        for (int x : arr) System.out.print(x + " ");
    }
}

