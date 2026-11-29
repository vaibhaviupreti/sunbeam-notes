package com.sunbeam;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept number from user
        System.out.print("Enter Number: ");
        int num = sc.nextInt();

        // Display given number
        System.out.println("Given Number: " + num);

        // Convert and display Binary, Octal, Hexadecimal
        String binary = Integer.toBinaryString(num);
        String octal = Integer.toOctalString(num);
        String hex = Integer.toHexString(num).toUpperCase(); // uppercase letters

        System.out.println("Binary equivalent: " + binary);
        System.out.println("Octal equivalent: " + octal);
        System.out.println("Hexadecimal equivalent: " + hex);
    }
}
