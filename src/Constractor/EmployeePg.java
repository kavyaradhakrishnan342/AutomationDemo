package Constractor;

public class EmployeePg {
	
	int emId;
	String emName;
    static String instituteName="Luminar";
	// Parameterized Constructor
	public EmployeePg(int emId, String emName)
	{
		this.emId=emId;
		this.emName=emName;
	}
	
	public void printDetails()
	{
	  System.out.println("Employee id="+emId);
	  System.out.println("Employee Name="+emName);
	  System.out.println("Inst Name="+instituteName);
	}
	public static void main(String[] args) {
		
		EmployeePg ob=new EmployeePg(101,"ammu"); //initializing values to instance variable through constructor
		ob.printDetails();
		EmployeePg ob2=new EmployeePg(102,"anu");
		ob2.printDetails();
	}

}
