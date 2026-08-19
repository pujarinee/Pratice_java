package com.pratice;

import java.util.Scanner;

public class PrintSumOfNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Num is :");
		int num = sc.nextInt();		
		
		int sum = 0;
		
		for(int i = 1;i<=num;i++) {
			sum+=i;
		}
		System.out.println("Sum of num is :"+sum);
		

	}

}
