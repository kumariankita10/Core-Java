package methods;

public class A {

	public static void main(String[] args) {
		System.out.println("Main Starts");
		A.m1();

	}
	public static void m1() {
		System.out.println("m1 starts");
		A.m2();
	}
	public static void m2() {
		System.out.println("m2 starts");
	}

}
