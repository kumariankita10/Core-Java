package questionpdf;
import java.util.*;
//Q13: write a java program to minimum occurrence character 
//and its count in a string? 
//Input: ramana output: r=1?

public class Qus13 {

	public static void main(String[] args) {
		String str="ankita";
		int[] frequency=new int[256];
		for(int i=0;i<str.length();i++) {
		 char ch=str.charAt(i);
		  frequency[ch]++;
	   //  System.out.print(frequency[ch]);
	}
		char minOccurChar=' ';
		int count=Integer.MAX_VALUE;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(frequency[ch]>0 && frequency[ch]<count ) {
				 minOccurChar=ch;
				 count=frequency[ch];
			}
	}
		System.out.println("minimum occurrence character is:"+minOccurChar);
		System.out.println("count of minimum occurrence character is:"+count);
		
	}

}
