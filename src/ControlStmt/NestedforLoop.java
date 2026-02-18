package ControlStmt;

public class NestedforLoop {

	public static void main(String[] args) {
		// nested loop *
		
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
