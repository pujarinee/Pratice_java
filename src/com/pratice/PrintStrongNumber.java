package com.pratice;

import java.util.Scanner;      

class PrintStrongNumber {      
    public static void main(String[] args) {      
        Scanner sc = new Scanner(System.in);      
        int num = sc.nextInt();      
        int temp = num;      
        int sum = 0;      
              
        for (int i =num;i>0;i/=10) {      
            int digit = i % 10;      
            int fact = 1;      
                  
            for (int j = 1; j <= digit; j++) {      
                fact = fact * j;      
            }      
                  
            sum = sum + fact;      
                  
        }      
              
        if (sum == num) {      
            System.out.println("The number is strong number");      
        } else {      
            System.out.println("The number is not strong number");      
        }      
    }      
}