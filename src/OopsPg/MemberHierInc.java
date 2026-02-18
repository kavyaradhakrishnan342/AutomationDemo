package OopsPg;

class Member{
	String name;
	int age;
	int phoneno;
	String address;
	int salary;
	public void printDetails() {
		System.out.println("name="+name);
		System.out.println("age="+age);
		System.out.println("phoneno="+phoneno);
		System.out.println("address="+address);
		System.out.println("salary="+salary);
	}
	
}
class Employee extends Member{
	String MemberSpec;
}
class Manager extends Member{
	String dept;
}
public class MemberHierInc {

	public static void main(String[] args) {
		Employee ob=new Employee();
		ob.name="ammu";
		ob.age=25;
		ob.phoneno=8137788;
		ob.address="puthenpurackal";
		ob.salary=200000;
		ob.printDetails();
		Manager ob1=new Manager();
		ob1.name="Anu";
		ob1.age=25;
		ob1.phoneno=81457788;
		ob1.address="puthenpurackall";
		ob1.salary=300000;
		ob1.printDetails();
				
		
	}

}
