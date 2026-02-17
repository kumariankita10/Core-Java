package com.filehandling;
import java.io.FileOutputStream;
import java.io.IOException;

public class Demo1 {

	public static void main(String[] args) throws IOException{
		FileOutputStream f=new FileOutputStream("E:\\java_m95\\File_Handling");
		//f.write("Ankita");
		String s="Ankita Singh";
		byte[] bytes=s.getBytes();
		f.write(bytes);
		f.close();
		

	}

}
