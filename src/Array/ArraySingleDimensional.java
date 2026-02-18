package Array;

import java.util.Scanner;

public class ArraySingleDimensional {

	public static void main(String[] args) {
	   
		Scanner sc=new Scanner(System.in);
		int[] a=new int[10];
		System.out.println("enter numbers :");
		for(int i=0;i<10;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("enter numbers are :");
		for(int i=0;i<10;i++)
		{
			System.out.println(a[i]);
		}

	}

}
