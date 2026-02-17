package questionpdf;

public class Palindrome {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("madam");
		
		String original=sb.toString();
		sb.reverse();
		if(original.equals(sb.toString())) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not a palindrome");
		}
		 
				

	}
}
