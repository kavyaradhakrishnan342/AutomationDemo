package ControlStmt;

public class ArmstrongNum {

	public static void main(String[] args) {
		// Armstrong number
		
		int n=153;
		int temp=n;
		int rem=0;
		int sum=0;
		
		while(n>0)
		{
			rem=n%10;
			sum=sum+rem*rem*rem;
			n=n/10;
		}
		if(temp==sum)
		{
			System.out.println("entered number is armstrong number ");
		}
		else
		{
			System.out.println("Not an armstrong number");
		}

	}

}
