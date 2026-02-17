package exppression;
import java.util.regex.*;

public class Qus3 {

	public static void main(String[] args) {
		Pattern p=Pattern.compile("a");
		Matcher m=p.matcher("banana");
		 while(m.find()) {
		 
			 System.out.println(m.start());
			 System.out.println(m.end());
			 System.out.println(m.group());
			 System.out.println("------");
		 }
				
}

}
