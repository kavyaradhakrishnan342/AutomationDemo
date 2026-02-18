package ControlStmt;

public class CountofDigit {

	public static void main(String[] args) {
		// count of a digit
		
		int n=456;
		int count=0;
		
		while(n>0)
		{
			n=n/10;
			count++;
		}
		System.out.println("count of digit= "+count);

	}

}
