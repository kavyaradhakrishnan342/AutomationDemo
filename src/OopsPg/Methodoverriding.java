package OopsPg;

class Parent2{
	public void job() {
		System.out.println("Enginner");
	}
}

class Son extends Parent2{

	@Override
	public void job() {
		System.out.println("Doctor");
		super.job();
	}
	
}
public class Methodoverriding {

	public static void main(String[] args) {
		Son ob=new Son();
		ob.job();
		

	}

}
