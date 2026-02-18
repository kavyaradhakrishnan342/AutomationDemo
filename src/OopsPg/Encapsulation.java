package OopsPg;

class Candidates{
	 
	private int cndidateId;
	private  String cndidateName;
	
	public int getCndidateId() {
		return cndidateId;
	}
	public void setCndidateId(int cndidateId) {
		this.cndidateId = cndidateId;
	}
	public String getCndidateName() {
		return cndidateName;
	}
	public void setCndidateName(String cndidateName) {
		this.cndidateName = cndidateName;
	}
	
}

public class Encapsulation {

	public static void main(String[] args) {
		Candidates ob=new Candidates();
		ob.setCndidateId(101);
		System.out.println(ob.getCndidateId());
		ob.setCndidateName("kavya");
		System.out.println(ob.getCndidateName());

	}

}
