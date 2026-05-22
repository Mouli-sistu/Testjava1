package cse.mouli;

public class Bank {
	
	static int accno=1235760; {
		accno=accno+1;
	}
	
	String name;
	int balance;
	long mobile;
	
	void display() {
		System.out.println("Serial No:"+accno);
		System.out.println("User Name:"+name);
		System.out.println("Account Balance:"+balance);
		System.out.println("Mobile number:"+mobile);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Bank b2 = new Bank();
		b2.name="mouli";
		b2.balance=0;
		b2.mobile=9705464286L;
		b2.display();
		Bank b3 = new Bank();
		b3.name="surya";
		b3.balance=200;
		b3.mobile=16587684165L;
		b3.display();
		Bank b4 = new Bank();
		b4.name="suresh";
		b4.balance=300;
		b4.mobile=16846846848L;
		b4.display();
		
	}

}
