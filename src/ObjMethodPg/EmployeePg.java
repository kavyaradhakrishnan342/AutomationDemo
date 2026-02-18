package ObjMethodPg;

public class EmployeePg {
    
	int empId;
	String empName;
	int salary;
	String empDesg;
    
	public static void main(String[] args) {
		//create object
		
		EmployeePg ob1=new EmployeePg();
		ob1.empId=101;
		ob1.empName="ammu";
		ob1.empDesg="test enginner";
		ob1.empDetails();
		
		EmployeePg ob2=new EmployeePg();
		ob2.empId=102;
		ob2.empName="manu";
		ob2.empDesg="QA";
		ob2.empDetails();
		
	}
	public void empDetails() {
		System.out.println(empId);
		System.out.println(empName);
		System.out.println(empDesg);
	}

}
