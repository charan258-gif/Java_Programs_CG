package com.codegnan.fundamentals;

public class Tax {
	static java.util.Scanner sc = new java.util.Scanner(System.in);

	public static void main(String[] args) {
		 System.out.println("Enter your Income");
		double income = sc.nextDouble();
		
		 double tax = (income<300000)?0.05*income
				  :(income<=1000000)?0.10*income
						  :0.15*income;
		 
		 tax = (income>2000000)?tax*0.99:tax;
		 System.out.println("total tax to pay :" +tax);
		
		
		
		

	}

}
