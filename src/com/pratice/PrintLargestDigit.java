package com.pratice;

import java.util.Scanner;

public class PrintLargestDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		int largestDigit = 0;
		
		
		while(num>0) {
			int digit = num%10;
			if(digit > largestDigit) {
		       largestDigit = digit;
		    }
			num /= 10;
		    	
		}
		System.out.println("Largest digit is : "+largestDigit);

	}

}
