package com.pratice;

import java.util.Scanner;

public class PrintSumOfEvOdPos {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		int oddPos = 0;
		int evenPos = 0;
		int position = 1;
		
		for(int i = num; i > 0; i /= 10) {
			int digit = i%10;
			if(position %2 ==0) {
				evenPos += digit;
			}
			else {
				oddPos += digit;
			}
			position++;

		}
		System.out.println(evenPos + " " + oddPos);
		
     

	}

}
