package com.codegnan.fundamentals;

public class DivisibleBy5And3 {
static java.util.Scanner sc = new java.util.Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int n = sc.nextInt();
		 
		 System.out.println("Numbers are Divisible by 3 and 5");
		
		for(int i=1;i<=n;i++) {
			if(i%3==0||i%5==0) {
				System.out.println(i);
			}
		}
		
		System.out.println("Numbers are Divisible by 3");
		for(int i=1;i<=n;i++) {
			if(i%3==0) {
				System.out.println(i);
			}
		}
		
		System.out.println("Numbers are Divisible by 5");
		for(int i=1;i<=n;i++) {
			if(i%5==0) {
				System.out.println(i);
			}
		}

	}

}
