package Constractor;

import java.util.Scanner;

public class VowelsCount {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string :");
		String s=sc.next();
		VowelsCount ob=new VowelsCount();
		int vwlcnt=ob.vowelsCount(s);
		System.out.println("Vowels count in entered string="+vwlcnt);
	    }   
        
	public int vowelsCount(String s)
	{
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
			{
				count++;
			}
		}
		return count;
	}
}
