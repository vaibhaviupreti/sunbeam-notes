package com;

class ModeOfArray {

    static int findMode(int[] arr) {
        int maxCount = 0;
        int mode = arr[0];

        for (int i = 0; i < arr.length; i++) {
            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == arr[i]) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                mode = arr[i];
            }
        }
        return mode;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 4, 4, 2, 7, 7, 7};
        System.out.println("Mode = " + findMode(arr));
    }
}
