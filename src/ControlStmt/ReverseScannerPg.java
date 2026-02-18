package ControlStmt;

import java.util.Scanner;

public class ReverseScannerPg {

	public static void main(String[] args) {
		// Reverse of a number using scanner class
		System.out.println("enter a number :");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int rem=0;
		int rev=0;
		
		while(n>0)
		{
			rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
        System.out.println("Reversed number= "+rev);
	}

}
