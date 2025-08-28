package com.codegnan.fundamentals;

import java.util.Scanner;
public class DiscountCalculator {
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int PurchaseAmount = sc.nextInt();
		
		if(PurchaseAmount>=100) {
			double Discount = 0.2*PurchaseAmount;
			System.out.println("Discount :" + Discount );
		}
		else if(PurchaseAmount>=50 && PurchaseAmount<100) {
			double Discount = 0.1*PurchaseAmount;
			System.out.println("Discount :" + Discount);
		}
		
		else {
			System.out.println("NO Discount");
		}
		

	}

}
