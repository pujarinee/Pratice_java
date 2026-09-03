package com.pratice;

import java.util.Scanner;

public class PrintSumOfDigitEvenOdd {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

	    System.out.println("Enter a number:");
	    int num = sc.nextInt();

	    int oddPosSum = 0;
	    int evenPosSum = 0;
	    int position = 1;
	    
	    for (int i = num; i > 0; i /= 10) {
	    	
	    	int digit = i % 10;
	    	if (position % 2 == 0) {
	    		evenPosSum += digit;
	    		
	    	} else {
	    		
	    		oddPosSum += digit;
	    		
	    	}

	            position++;
	        }

	        System.out.println("Sum of digits at even positions = " + evenPosSum);
	        System.out.println("Sum of digits at odd positions = " + oddPosSum);

	        sc.close();
	    }
	}  
	  