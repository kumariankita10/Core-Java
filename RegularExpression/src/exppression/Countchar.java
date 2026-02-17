package exppression;

import java.util.regex.*;

public class Countchar {

	public static void main(String[] args) {
		Pattern p = Pattern.compile("a");
		Matcher m = p.matcher("banana");

		int count = 0;
		while (m.find()) {
			count++;

		}
		System.out.println(count);

	}

}
