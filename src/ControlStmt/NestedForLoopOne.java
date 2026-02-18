package ControlStmt;

public class NestedForLoopOne {

	public static void main(String[] args) {
		// Nested for loop print 1234 pattern
		int row=5;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(j +" ");
			}
			System.out.println("");
		}
	}

}
