package com.codegnan.fundamentals;

import java.util.Scanner;

public class AreaOfCircle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter Radius");
		 int radius = sc.nextInt();
		 double area = 3.14*radius*radius;
		 System.out.println("area of circle is :" +area);
		 sc.close();
		 
	}

}
