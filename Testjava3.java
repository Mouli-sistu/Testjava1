package cse.mouli;

public class Testjava3 {
	
	static void show() {
		int a=10;
		int b=20;
		int s=a+b;
		System.out.println(s);
	}
	
	
	static int count=0; {
		count=count+1;
	}

	public static void main(String[] args) {
		System.out.println("main method");
		show();
		Testjava3 c = new Testjava3();
		Testjava3 d = new Testjava3();
		Testjava3 e = new Testjava3();
		Testjava3 f = new Testjava3();
		System.out.println(count);
	}

}
 