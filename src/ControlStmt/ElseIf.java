package ControlStmt;

public class ElseIf {

	public static void main(String[] args) {
		// Else if program
		
		int a=10, b=20, c=30;
		if(a>b && a>c)
		{
			System.out.println("a is greater");
		}
		else if(b>a && b>c)
		{
			System.out.println("b is greater");
		}
		else
		{
			System.out.println("c is greater");
		}
	}

}
