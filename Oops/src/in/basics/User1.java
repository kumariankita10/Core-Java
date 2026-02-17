package in.basics;

public class User1 {
	int age;// Instance Variable/Global VAriable/Non Static variable

	public static void main(String[] args) {
		User1 ankita = new User1();// Object Creation 1
		ankita.age = 20;// Initializing instance variable
		System.out.println(ankita.age);

		User1 aman = new User1();// Object Creation 2
		aman.age = 25;// Initializing Instance Variable
		System.out.println(aman.age);

	}

}
