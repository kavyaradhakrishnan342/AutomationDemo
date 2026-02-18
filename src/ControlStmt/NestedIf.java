package ControlStmt;

public class NestedIf {

	public static void main(String[] args) {
		// Nested if program
		
		int age=15, weight=55;
		if(age>=18) 
		{
		   if(weight>=50)
		     {
			System.out.println("person is eligible for blood donation");
		     }
		    else
		    {
			System.out.println("under weight");
		    }
		}
		 else
		 {
		System.out.println("not eligibile:Minor");
		  }
	
	}

}
