package com.pratice;

import java.util.Scanner;

public class PrintCountFrequencyOfDigit {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		System.out.println("Enter digit:");
		int digit = sc.nextInt();
		int countDigit = 0;
		
		
		while(num>0) {
			int divDigit = num%10;
			if(divDigit == digit) {
				countDigit ++;
			}
			num /= 10;
		}
		System.out.println("Digit "+digit+" occurs "+countDigit+" times");	

	}

}
