package cse.mouli;

public class Testjava2 {
	void tmethod1() {
		System.out.print("method1 is called");
		tmethod2();
	}
	void tmethod2() {
		System.out.print("method2 is called");
		Testjava2 t= new Testjava2();
		t.tmethod3();
				
	}
	static void tmethod3() {
		System.out.print("method3 is called");
	}
	void tmethod4() {
		tmethod5();
		System.out.print("method4 is called");
	}
	void tmethod5() {
		tmethod1();
	}
}
