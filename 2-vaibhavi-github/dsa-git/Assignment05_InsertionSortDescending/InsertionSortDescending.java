package com;

class InsertionSortDescending {

    static void insertionSortDescending(int[] arr) {

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] < key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 7};

        insertionSortDescending(arr);

        System.out.println("Sorted in descending order:");
        for (int x : arr) System.out.print(x + " ");
    }
}

