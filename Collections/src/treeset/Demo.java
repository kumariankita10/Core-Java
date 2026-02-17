package treeset;
import java.util.ArrayList;


public class Demo {

	public static void main(String[] args) {
		ArrayList<Object> a=new ArrayList<Object>();
		 a.add(10);
		 a.add(30);
		 a.add(10.5);
		 a.add(10.77);
		 a.add("Hi");
		 a.add('A');
		 System.out.println(a);
		 
		 for(int i=0;i<=a.size()-1;i++) {
			 System.out.println(a.get(i));
		 }
		 System.out.println("-------");
		 for(Object o:a) {
			 System.out.println(o);
		 }
		 System.out.println("----------");
		 
		 ArrayList<Object> b=new ArrayList<Object>();
		  b.add("Ankita");
		  b.addAll(a);
		  System.out.println(b);
		  System.out.println(b.size());
		  System.out.println(a.size());
		  System.out.println(b.contains("Hi"));
		  System.out.println(b.containsAll(a));
		  b.removeAll(a);
		  System.out.println(b);//Ankita
		  System.out.println(b.isEmpty());//false
		  b.clear();
		  System.out.println(b.isEmpty());//true
		  
		  System.out.println(a);//Before add another value at 1 index and after reomve element from b 
		  a.add(1,40);
		  System.out.println(a);//after add 40 at index 1 sfift all the value right side 
		  a.set(2,50);
		  System.out.println(a);//after add 50 at index 2 and at only 2 index 50 will be inserted rest will be same 
		  
		  
		  
		  
		  
		   
		  
		 
		  
		  
		  
	}

	
}


