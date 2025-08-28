package com.codegnan.fundamentals;

public class Discount {
static java.util.Scanner sc = new java.util.Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int Bill = sc.nextInt();
		
		if(Bill>=1000) {
			double Discount = 0.10*Bill;
			System.out.println("Discount = " + Discount );
			Bill = Bill-(int)Discount;
			System.out.println("Bill = " + Bill);
			
		}
		
		

	}

}
