package com.pratice;

import java.util.Scanner;

class PrintPrimeNumbersInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int low = sc.nextInt();
        int high = sc.nextInt();
        
        for (int num = low; num <= high; num++) {
            if (num < 2) {
                continue; 
            }
            
            int count = 0;

            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    count++;
                }
            }
            
            if (count == 2) {
                System.out.print(num + " ");
            }
        }
    }
}
