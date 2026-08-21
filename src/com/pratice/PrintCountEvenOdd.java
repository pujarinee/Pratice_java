package com.pratice;

import java.util.Scanner;

public class PrintCountEvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the num :");
		int num = sc.nextInt();
		int evenCount = 0;
		int oddCount = 0;
		
		while(num>0) {
			int digit = num % 10;
			if(digit %2 ==0) {
				evenCount ++;
				
			}
			else {
				oddCount++;
			}
			num /= 10;
		}
		System.out.println(evenCount);
		System.out.println(oddCount);

	}

}
