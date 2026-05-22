package cse.mouli;

public class Garbage {
	int gid;
	String gname;
	String gbranch;
	long gphno;
	
	void dispaly() {
		System.out.println("ID:"+gid);
		System.out.println("Name:"+gname);
		System.out.println("Branch:"+gbranch);
		System.out.println("Phone No:"+gphno);
	}
	@Override
	protected void finalize()  {
		System.out.println("finalize called");
	}
	
	void method() {
		Garbage g = new Garbage();
	}
	
	Garbage i;
	public static void main(String[] args) {
		System.out.println("main method started");
		Garbage g1 = new Garbage();
		Garbage g2 = new Garbage();
		Garbage g3 = new Garbage();
		Garbage g4 = new Garbage();
		Garbage g5 = new Garbage();
		Garbage g6 = new Garbage();
		Garbage g7 = new Garbage();

		g1 = null;
		g2=g3;
		
		g4.i=g5;
		g5.i=g6;
		g6.i=g7;
		g4=null;
		g5=null;
		g6=null;

		System.gc();
		System.out.println("main method ended");
	}

}
