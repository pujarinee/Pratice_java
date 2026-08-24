package com.pratice;

import java.util.Scanner;

public class PrintProductOfdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		int product = 1;
		
		for(int i = num; i > 0; i /= 10) {
			int digit = i%10;
			product *= digit;
			
		}
		System.out.println("Product of digits is: " + product);
		
     
	}

}
