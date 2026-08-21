package com.pratice;

import java.util.Scanner;

public class PrintFactorialNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter num is :");
		int num = sc.nextInt();
		
		int factNum = 1;
		
		for(int i = num;i>=1;i--) {
			factNum *=i;
  		}
		System.out.println(factNum);

	}

}
