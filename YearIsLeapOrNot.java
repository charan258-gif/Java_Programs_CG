package com.codegnan.fundamentals;

public class YearIsLeapOrNot {
static java.util.Scanner sc = new java.util.Scanner(System.in)
;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		long n = sc.nextLong();
		
		if(n%400==0) {
			System.out.println("Leap Year");
		}
		else if(n%100==0){
			System.out.println("Not A Leap Year");
		}
		else if(n%4==0){
			System.out.println("Leap Year");
		}
		else {
			System.out.println("Not A Leap Year");
		}
		
	}

}
