package cse.mouli;

public class Testjava1 {
	
	void tmethod1() {
		System.out.println("method1 is called");	
	}
	
	void tmethod2() {
		System.out.println("method2 is called");
	}
	
	static void tmethod3() {
		System.out.println("method3 is called");
		Testjava1 t= new Testjava1();
		t.tmethod1();
		Testjava1 b= new Testjava1();
		b.tmethod2();
	}
	
	static{
		tmethod3();
		}
	public static void main(String[] args) {

	}
}
