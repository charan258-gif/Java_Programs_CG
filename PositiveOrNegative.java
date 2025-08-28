package com.codegnan.fundamentals;

public class PositiveOrNegative {
static java.util.Scanner sc = new java.util.Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = sc.nextInt();
		
		if(n>0) {
			System.out.println("Positive Number");
		}
		else if(n<0) {
			System.out.println("Negative Number");
		}
		else  {
			System.out.println("Zero");
		}
	}

}
