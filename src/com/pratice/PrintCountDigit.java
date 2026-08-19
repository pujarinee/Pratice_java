package com.pratice;

import java.util.Scanner;

public class PrintCountDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the num is :");
		int num = sc.nextInt();
		
		int count=0 ;
		
		while(num >0 ) {
			num /= 10;
			count ++ ;
			
		}
		System.out.println(count);

	}

}
