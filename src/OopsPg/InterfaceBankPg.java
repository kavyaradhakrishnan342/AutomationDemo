package OopsPg;

import java.util.Scanner;

interface BankM{
	public void accountDetails();
	public void balance();
	public void withdraw();
	public void deposit();
}

class FederalBank implements BankM{
	
	int accntnum;
	int balance=100000;
	static String bankName="Federal Bank";
	int withdrw;
	int deposit;
	Scanner sc=new Scanner(System.in);
	
	@Override
	public void accountDetails() {
		System.out.println("Enter your account number :");
		accntnum=sc.nextInt();
		System.out.println("Your account details are: "+"\n"+accntnum+"\n"+"Current balance="+balance+"\n"+bankName);
		
	}
	@Override
	public void balance() {
		System.out.println("Your current balance is :"+balance);
		
	}
	@Override
	public void withdraw() {
		System.out.println("Enter the amount to withdraw :");
		withdrw=sc.nextInt();
		balance=balance-withdrw;
		System.out.println("Your final balace is:"+balance);
		
	}
	@Override
	public void deposit() {
		System.out.println("Enter the amount to deposit :");
		deposit=sc.nextInt();
		balance=balance+deposit;
		System.out.println("Your final balance is:"+balance);
		
	}
	
}


public class InterfaceBankPg {

	public static void main(String[] args) {
		FederalBank ob=new FederalBank();
		ob.accountDetails();
		ob.balance();
		ob.withdraw();
		ob.deposit();
		
		

	}

}
