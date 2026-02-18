package OopsPg;
class Animal1{
	public void animalMethod() {
		System.out.println("Animal properties");
	}
}
class Lion extends Animal1{
	public void lionMethod() {
		System.out.println("Lion Properties");
	}
}
class Tiger extends Animal1{
	public void tigerMethod() {
		System.out.println("Tiger properties");
	}
}

public class HierarchicalInhrtnc {

	public static void main(String[] args) {
		Tiger ob=new Tiger();
		ob.tigerMethod();
		ob.animalMethod();
		Lion ob1=new Lion();
		ob1.lionMethod();
		ob1.animalMethod();
		
		

	}

}
