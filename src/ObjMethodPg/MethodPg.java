package ObjMethodPg;

public class MethodPg {

	public static void main(String[] args) {
		// different type of method program
		
		MethodPg ob=new MethodPg();
		ob.add();
		ob.sub(50, 30);
		int m=ob.multi();
		System.out.println("multi="+m);
		double d=ob.div(50, 2.0);
		System.out.println("div="+d);
		
	}
	
	// Method without return type and without parameters
	public void add()
	{
		int a=10,b=20;
		int sum=a+b;
		System.out.println("add=" +sum);
	}
	
	//Method without return type and with parameters
	public void sub(int a, int b)
	{
		int c=a-b;
		System.out.println("sub="+c);
	}
	 
	// Method with return type and without parameters
	public int multi()
	{
		int a=10,b=20;
		int c=a*b;
		return c;
		
	}
	
	//Method with return type and with parameters
	public double div(double a, double b)
	{
		double c=a/b;
		return c;
	}
	

}
