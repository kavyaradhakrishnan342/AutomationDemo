package ControlStmt;

public class Calculator {

	public static void main(String[] args) {
		// calculator using switch statement
		
	    int a=20, b=30;
		char c='+';
		switch(c)
		{
		case '+':System.out.println("Result="+(a+b));
		break;
		case '-':System.out.println("result="+(a-b));
		break;
		case '*':System.out.println("result="+(a*b));
		break;
		case '/':System.out.println("result="+(a/b));
		break;
		default :System.out.println("invalid operation");
		
		}

	}

}
