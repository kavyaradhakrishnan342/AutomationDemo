package ControlStmt;

public class WhileLoopReverse {

	public static void main(String[] args) {
		// Reverse of numbers using while loop
		
		int n=6534;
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
