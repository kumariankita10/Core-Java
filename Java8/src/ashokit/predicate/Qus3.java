package ashokit.predicate;

import java.util.function.Predicate;

public class Qus3 {

	public static void main(String[] args) {
	 Predicate<Integer> p=num->num%2==0;
	 System.out.println(p.test(25));
	 System.out.println(p.test(2));

	}

}
