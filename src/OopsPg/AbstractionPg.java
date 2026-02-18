package OopsPg;

abstract class Car{
	abstract public void mileage();
	public void speedLimit() {
		System.out.println("car speed Limit");
	}
}
class Kia extends Car{

	@Override
	public void mileage() {
		System.out.println("Kia - Mileage");
		}
}
 class Lexus extends Car{

	@Override
	public void mileage() {
		System.out.println("Lexus - Mileage");
		
	}
	 
 }


public class AbstractionPg {

	public static void main(String[] args) {
		Kia ob=new Kia();
		ob.speedLimit();
		ob.mileage();
		Lexus ob1=new Lexus();
		ob1.speedLimit();
		ob1.mileage();
		
		}

}
