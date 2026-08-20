package com.pratice;

import java.util.Scanner;

public class PrintPalindromeNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the num is :");
	    int num = sc.nextInt();
	    int originalNum = num;
	    int revNum= 0;
	    
	    while(num > 0) {
	    	int digit =num % 10;
	        revNum = revNum *10 +digit;
	    	num/=10;
	    }
	    if(originalNum == revNum) {
	    	System.out.println("Palindrome number");
	    }else {
	    	System.out.println("Not Palindrome number");
	    }


	}

}
