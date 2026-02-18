package OopsPg;

class Animal{
	
	public void animalMethod() {
		System.out.println("Animal properties");
	}
}

class Dog extends Animal{
	
	public void dogMethod() {
		System.out.println("Dog propertites");
	}
}

class Pup extends Dog{
	
	public void pupMethod() {
		System.out.println("Puppy properties");
	}
}

public class MultiLevelInhertitance {

	public static void main(String[] args) {
		Pup ob=new Pup();
		ob.pupMethod();
		ob.dogMethod();
		ob.animalMethod();
		
		

	}

}
