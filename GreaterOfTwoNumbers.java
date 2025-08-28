package com.codegnan.fundamentals;

public class GreaterOfTwoNumbers {
static java.util.Scanner sc = new java.util.Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=sc.nextInt();
		int m=sc.nextInt();
		
		if(n>m) {
			System.out.println(n + "is greater");
		}
		else if(m>n) {
			System.out.println(m + "is greater");
		}
		else {
			System.out.println("Both are equal");
		}

	}

}
