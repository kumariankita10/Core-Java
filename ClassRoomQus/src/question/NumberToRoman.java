package question;

import java.util.Map;
import java.util.LinkedHashMap;

public class NumberToRoman {

	public static void main(String[] args) {
		int n = 1200;
		System.out.println(convert(n));

	}

	public static String convert(int num) {
		Map<Integer, String> m = new LinkedHashMap<Integer, String>();
		m.put(1, "I");
		m.put(4, "IV");
		m.put(5, "V");
		m.put(9, "IX");
		m.put(10, "X");
		m.put(40, "XL");
		m.put(50, "L");
		m.put(90, "XC");
		m.put(100, "C");
		m.put(400, "CD");
		m.put(500, "D");
		m.put(900, "CM");
		m.put(1000, "M");

		int[] a = { 1000, 900, 500, 400, 100, 50, 40, 10, 9, 5, 4, 1 };
		String res = " ";
		for (int value : a) {
			while (num >= value) {
				res += m.get(value);
				num = num - value;

			}
		}
		return res;

	}

}
