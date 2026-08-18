package com.pratice;

import java.util.Scanner;

public class PrintEvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("The num is : " );
		int num = sc.nextInt();
		
		if(num % 2 == 0) {
			System.out.println("Even num is :" +num);
			
		}
		else {
			System.out.println("Odd num is :"+num);
		}

	}

}
