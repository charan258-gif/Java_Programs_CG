package com.codegnan.fundamentals;

public class PassOrFail {
static java.util.Scanner sc = new java.util.Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.out.println("Enter Student Name");
		
		int n = sc.nextInt();
		
		if(n<0||n>100) {
			System.out.println("Enter Valid marks");
		}
		else if(n>=35) {
			System.out.println("Pass");
		}
		
		else {
			System.out.println("Fail");
		}
          
         }

}
