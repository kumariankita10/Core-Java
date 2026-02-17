package in.str;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import methods.Replace;

public class Remove_Duplicate {

	public static void main(String[] args) {
		String str = "banana";
		while (str.length() > 0) {
			char ch = str.charAt(0);
			String s = str.replace(String.valueOf(ch), "");
			int count = str.length() - s.length();
			if (count >= 1) {
				System.out.print(ch + " ");
			}
			str = s;
		}

	}

}
