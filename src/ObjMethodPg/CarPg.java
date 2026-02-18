package ObjMethodPg;

public class CarPg {
	
	String model;
	String color;
	String brand;

	public static void main(String[] args) {
		
		CarPg ob1=new CarPg();
		ob1.model="civic";
		ob1.color="white";
		ob1.brand="honda";
		ob1.carDetails();
		
		CarPg ob2=new CarPg();
		ob2.model="RAV4";
		ob2.color="black";
		ob2.brand="toyota";
		ob2.carDetails();
		
	}
	public void carDetails() {
		System.out.println(model);
		System.out.println(color);
		System.out.println(brand);
	}

}
