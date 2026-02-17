package com.practice;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Regex {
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
