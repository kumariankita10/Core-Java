package com.filehandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;

public class ReadData {

	public static void main(String[] args) throws IOException {
		File file=new File("E:\\java_m95\\basics\\src\\basics\\even_odd.java");
		FileInputStream f=new FileInputStream (file);
		FileWriter fw=new FileWriter("E:\\java_m95\\File_Handling\\c.txt");
		if(file.canRead()) {
			int n=f.read();
			while(n!=-1) {
				fw.write((char)n);
				n=f.read();
			}
		}else {
			System.out.println("Can't Read");
		}
		f.close();
		fw.close();
		
		
		

	}

}
