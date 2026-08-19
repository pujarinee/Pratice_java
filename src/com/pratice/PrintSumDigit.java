package com.pratice;

import java.util.Scanner;

public class PrintSumDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the num is :");
		int num = sc.nextInt();
		
	
		int sum = 0;
		
		while(num >0 ) {
			int digit =num% 10;
			sum =sum+ digit;
			num /=10;
			
		}
		System.out.println("The sum of digit is : " +sum);

	}

}
