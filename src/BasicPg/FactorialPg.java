package BasicPg;

import java.util.Scanner;

public class FactorialPg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int n;
	        long fact = 1;

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        n = sc.nextInt();

	        for (int i = 1; i <= n; i++) {
	            fact = fact * i;
	        }

	        System.out.println("Factorial of " + n + " is: " + fact);

	}

}
