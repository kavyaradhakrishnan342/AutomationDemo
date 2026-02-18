package Array;

import java.util.Scanner;

public class StringArray {

	public static void main(String[] args) {
		// String Array single dimensional array
		
		Scanner sc=new Scanner(System.in);
		System.out.println("how many fruits");
		int n= sc.nextInt();
		sc.nextLine();
		
		String[] fruits=new String[n];
		for (int i=0;i<n;i++)
		{
			System.out.println("Enter fruit" +(i+1) + ":");
			fruits[i]=sc.nextLine();
		}
		System.out.println("your fruits list:");
		for(String fruit:fruits)
		{
			System.out.println(fruit);
		
		}
		sc.close();
		
	}

}
