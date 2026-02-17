package stringBufferMethods;

public class Replace {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("Ankita Singh");
		System.out.println(sb.replace(1, 3, "aa"));
		
		StringBuffer sb1=new StringBuffer("Hello World");
		System.out.println(sb1.replace(6, 11 , "Java"));
		

	}

}
