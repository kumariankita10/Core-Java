package inheritance;

interface Ankita {

	public void m1();//m1 abstract method
	
}

public class Ex1 implements Ankita {
	public void m1() {//override m1 method its madatory 
		System.out.println("m1 called");
	}

	public static void main(String[] args) {
		Ex1 ex = new Ex1();
		ex.m1();

	}

}
