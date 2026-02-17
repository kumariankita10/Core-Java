package com.filehandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.*;

public class Assignment2 {

	public static void main(String[] args) throws IOException {

		FileWriter f = new FileWriter("E:\\java_m95\\File_Handling\\numbers.txt");
		BufferedWriter bw = new BufferedWriter(f);

		bw.write("My number: 9973446490\n");
		bw.write("2ND Number: 9471632470\n");
		bw.write("3RD Number: 0332456781\n");
		bw.write("4Th Number: 8123456789\n");
		bw.write("5Th Number: 9876543210\n");

		bw.close();

		FileReader f1 = new FileReader("E:\\java_m95\\File_Handling\\numbers.txt");
		BufferedReader br = new BufferedReader(f1);

		String str;
		int count = 0;

		Pattern p = Pattern.compile("[6-9][0-9]{9}");

		while ((str = br.readLine()) != null) {
			Matcher m = p.matcher(str);

			while (m.find()) {
				count++;
			}
		}

		br.close();
		System.out.println("Total Indian mobile numbers: " + count);

	}

}
