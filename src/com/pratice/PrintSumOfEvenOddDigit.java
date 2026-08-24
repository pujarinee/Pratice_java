package com.pratice;

import java.util.Scanner;

public class PrintSumOfEvenOddDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		int sumOfEven = 0;
		int sumOfOdd = 0;
		
		
		while(num>0) {
			int digit = num%10;
			if(digit %2 == 0) {
				sumOfEven += digit;
			}else {
				sumOfOdd += digit;
			}
		    num /= 10;
		}
		System.out.println(sumOfEven);	
		System.out.println(sumOfOdd);
		
		

	}

}
