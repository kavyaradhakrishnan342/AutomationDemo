package OopsPg;

class Parent{
	
	int age;
	
	public void parentMethod() {
		
		System.out.println("Parents properties");
	}
}

class Child extends  Parent{
	 
	public void childMethod() {
		
		System.out.println("Child properties");
	}
}
public class SingleLevelInhrtnc {

	public static void main(String[] args) {
		
		Child ob=new Child();
		ob.childMethod();
		ob.parentMethod();
		
	}

}
