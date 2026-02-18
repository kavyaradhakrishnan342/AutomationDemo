package StringClass;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// Reverse of a string
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string :");
		String s=sc.next();
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--)//i=4 3 2 1 0
		{
			rev=rev+s.charAt(i);
		}
		System.out.println("Reversed string= "+rev);
	}

}
