package com.filehandling;
import java.io.File;
import java.io.IOException;import java.io.File;
import java.io.FileWriter;

public class WriteData {

	public static void main(String[] args) throws IOException {
		File file=new File("E:\\java_m95\\File_Handling\\c.txt");
		FileWriter f=new FileWriter(file);
		if(file.canWrite()) {
		 f.write("My Name is Ankita");
		}
 
	}
}


