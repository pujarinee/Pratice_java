package com.pratice;

import java.util.Scanner;

class PrintPerfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;
        
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }
        
        if (sum == num) {
            System.out.println("The number is Perfect number");
        } else {
            System.out.println("The number is not Perfect number");
        }
    }
}
