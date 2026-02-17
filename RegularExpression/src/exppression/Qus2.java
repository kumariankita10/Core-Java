package exppression;
import java.util.regex.*;

public class Qus2 {

	public static void main(String[] args) {
	 Pattern p=Pattern.compile("an");
	 Matcher m=p.matcher("ankita");
	 
	 while(m.find()) {
		 System.out.println(m.start());
		 System.out.println(m.end());
		 System.out.println(m.group());
		 
		 
	 }
	 
	 
	 

	}

}
