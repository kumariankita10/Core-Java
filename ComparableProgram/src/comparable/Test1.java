package comparable;
import java.util.Arrays;

public class Test1 {

	public static void main(String[] args) {
		  String [] a= {"Ankita","Ashish","Aakriti"};//String already implements comparable
		  Arrays.sort(a);//internally call compareTo() 
		  for(String s:a) {
			  System.out.println(s);
		  }
		  
 
	}

}
