package exppression;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Qus5 {
	public static void main(String[] args) {
		Pattern p=Pattern.compile("[amc]");
		Matcher m=p.matcher("banana");
		 while(m.find()) {
		 
			 System.out.println(m.start());
			 System.out.println(m.end());
			 System.out.println(m.group());
			 System.out.println("------");
		 }
				
}
}
