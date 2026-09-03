package com.pratice;

import java.util.Scanner;

class PrintArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;
        
        int temp = num;
        for (int i = num; i > 0; i = i / 10) {
            int rem = i % 10;
            sum = sum + (rem * rem * rem);
        }
        
        if (sum == temp) {
            System.out.println("The number is Armstrong number");
        } else {
            System.out.println("The number is not Armstrong number");
        }
    }
}
