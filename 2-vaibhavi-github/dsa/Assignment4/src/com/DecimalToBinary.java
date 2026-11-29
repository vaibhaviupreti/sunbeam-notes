package com;

class DecimalToBinary {

    static void printBinary(int n) {
        if (n == 0) {
            return;   
        }

        printBinary(n / 2);  
        System.out.print(n % 2);  
    }

    public static void main(String[] args) {
        int n = 13;

        if (n == 0) {
            System.out.print(0);
        } else {
            printBinary(n);
        }
    }
}
