package com.pratice;

import java.util.Scanner;

class PrintAutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int sqnum = num * num;
        int digit = 0;
        int count = 0;

        for (int i = num; i > 0; i = i / 10) {
            count++;
        }

        int divisor = 1;

        for (int i = 1; i <= count; i++) {
            divisor = divisor * 10;
        }

        for (int i = sqnum; i > 0; i = i / divisor) {
            digit = i % divisor;
        }

        if (digit == num) {
            System.out.println("The number is automorphic number");
        } else {
            System.out.println("The number is not automorphic number");
        }
    }
}
