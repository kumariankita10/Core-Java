package ashokit.predicate;

import java.util.function.Predicate;

//Check String Length > 5
public class Qus4 {

	public static void main(String[] args) {
		Predicate<String> p= str->str.length()>5;
		System.out.println(p.test("Ankita"));

	}

}
