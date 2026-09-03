package com.pratice;

import java.util.Scanner;

public class PrintLCM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        int larger = (num1 > num2) ? num1 : num2;

        for (int i = larger; ; i++) {

            if (i % num1 == 0 && i % num2 == 0) {
                System.out.println("LCM = " + i);
                break;
            }
        }

        sc.close();
    }
}