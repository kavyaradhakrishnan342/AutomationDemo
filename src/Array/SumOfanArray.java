package Array;

import java.util.Scanner;

public class SumOfanArray {

	public static void main(String[] args) {
		// sum of an array
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter array Size :");
		int size=sc.nextInt();
		int[] ar=new int[size];
		int sum=0;
		System.out.println("Enter number :");
		
		for(int i=0;i<size;i++)
		{
			ar[i]=sc.nextInt();
			sum=sum+ar[i];
		}
		System.out.println("Sum of entered numbers= "+sum);
		System.out.println("Average of entered numbers= "+sum/size);
		
	}

}
