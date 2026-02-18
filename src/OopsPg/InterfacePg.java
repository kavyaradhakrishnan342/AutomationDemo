package OopsPg;

interface Bike{
	public void speed();
	public void acceleration();
}

class Pulsar implements Bike{

	@Override
	public void speed() {
		System.out.println("Pulsar speed");
		
	}

	@Override
	public void acceleration() {
		System.out.println("Pulsar acceleration");
		
	}
	
}

class Bullet implements Bike{

	@Override
	public void speed() {
		System.out.println("Bullet speed");
		
	}

	@Override
	public void acceleration() {
		System.out.println("Bullet acceleration");
		
	}
	
}
public class InterfacePg {

	public static void main(String[] args) {
		Bullet ob=new Bullet();
		ob.speed();
		ob.acceleration();
		Pulsar ob1=new Pulsar();
		ob1.speed();
		ob1.acceleration();
		
	}

}
