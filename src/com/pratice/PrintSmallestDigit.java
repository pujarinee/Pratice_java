package com.pratice;

import java.util.Scanner;

public class PrintSmallestDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		int smallestDigit = 9;
		
		
		while(num>0) {
			int digit = num%10;
			if(digit < smallestDigit) {
		       smallestDigit = digit;
		    }
			num /= 10;
		    	
		}
		System.out.println("Largest digit is : "+smallestDigit);
	}

}
