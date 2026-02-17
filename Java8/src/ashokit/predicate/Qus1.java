package ashokit.predicate;

import java.util.function.Predicate;

public class Qus1 {

	public static void main(String[] args) {
		Predicate<Integer> p = i -> i > 10;// Predefined Functional Interface
		System.out.println(p.test(5));// One abstract method test()

	}

}
