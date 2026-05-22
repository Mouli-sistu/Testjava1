package cse.mouli;

public class Test {
	void tmethod1() {
		System.out.println("method1 is called");	
	}
	
	void tmethod2() {
		System.out.println("method2 is called");
	}
	
	static void tmethod3() {
		System.out.println("method3 is called");
		Test t= new Test();
		t.tmethod1();
		Test b= new Test();
		b.tmethod2();
	}
	
	static{
		tmethod3();
		}
	public static void main(String[] args) {

	}

}
