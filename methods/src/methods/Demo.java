package methods;

public class Demo {
	static void m1() {
		System.out.println("m1 starts");
		System.out.println("m1 ends");
		System.out.println("-----------");
		
	}
	 public static void main(String[] args) {
	    System.out.println("Main method starts");// always execution starts from main method for this not this is the example
	                                                    
	    Demo.m1();
	    Demo.m1();
	    
	    System.out.println("Main method ends");
	

	}

}
