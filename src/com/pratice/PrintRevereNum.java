package com.pratice;

import java.util.Scanner;

public class PrintRevereNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the num is :");
	    int num = sc.nextInt();
	    int revNum= 0;
	    
	    while(num > 0) {
	    	int digit =num % 10;
	        revNum = revNum *10 +digit;
	    	num/=10;
	    }
	    System.out.println("Reverse num is :"+revNum);

	}

}
