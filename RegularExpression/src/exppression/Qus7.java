package exppression;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Qus7 {
	public static void main(String[] args) {
		Pattern p=Pattern.compile("a[123]c");
		Matcher m=p.matcher("abca1ca2c");
		 while(m.find()) {
		 
			 System.out.println(m.start());
			 System.out.println(m.end());
			 System.out.println(m.group());
			 System.out.println("------");
		 }
				
}
}
