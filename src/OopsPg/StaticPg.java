package OopsPg;

public class StaticPg {
	int stId;
	int stName;
	static String companyName="Luminar";
	static final double pi=3.14;

	public static void main(String[] args) {
		StaticPg ob=new StaticPg();
		System.out.println(companyName);
		System.out.println(pi);
		

	}

}
