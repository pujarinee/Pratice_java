package com.pratice;

import java.util.Scanner;

public class PrintPosNegZero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Num is :");
		int num = sc.nextInt();
		
		if(num >= 1) {
			System.out.print("Positive");
		}else if(num == 0) {
			System.out.print("Zero");
		}else {
			System.out.print("Negative");
		}

	}

}
