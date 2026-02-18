package ControlStmt;

import java.util.Scanner;

public class ScannerPg {

	public static void main(String[] args) {
		// Scanner program
		System.out.println("enter number :");
		Scanner sc=new Scanner(System.in);
		
		//nextInt(); integer
		//next(); String
		//nextLine(); string space name example kavya megha
		//next().charAt(); character
		//nextDouble();
		
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("enter your name");
		String name=sc.next();
		System.out.println(name);
		System.out.println(a+b);

	}

}
