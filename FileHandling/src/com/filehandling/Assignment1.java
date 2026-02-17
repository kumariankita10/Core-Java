package com.filehandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Assignment1 {

	public static void main(String[] args) throws IOException {
		FileWriter f = new FileWriter("E:\\java_m95\\File_Handling\\D.txt");

		BufferedWriter bw = new BufferedWriter(f);
		bw.write("My name is Ankita Kumari I am From Bhagalpur Bihar");
		bw.close();

		FileReader f1 = new FileReader("E:\\java_m95\\File_Handling\\D.txt");
		BufferedReader br = new BufferedReader(f1);

		String str;
		int wordCount = 0;

		while ((str = br.readLine()) != null) {
			String[] words = str.split("\\s+");
			wordCount += words.length;
		}

		br.close();

		System.out.println("Total number of words: " + wordCount);

	}

}
