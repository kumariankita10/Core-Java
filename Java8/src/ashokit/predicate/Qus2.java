package ashokit.predicate;

import java.util.function.Predicate;

public class Qus2 {

	public static void main(String[] args) {
		String[] names= {"Ankita","Aman","Priyanka","Kamya"};
		 Predicate<String> p= name -> name.charAt(0)=='A';
		 
		 for(String name:names) {
			 if(p.test(name)) {
				 System.out.println(name);
			 }
		 }
	  
	}
}
