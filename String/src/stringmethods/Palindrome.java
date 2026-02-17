package stringmethods;

public class Palindrome {
	
	static boolean IsPalindrome(String s1) {
		 char[] a=s1. toCharArray();
		 
	       int i=0,j=a.length-1;
		      while(i<j) {
	         	
		   if(a[i]!=a[j]) return false;
		     i++;
		     j--;
}
		      return true;
	     }

	public static void main(String[] args) {
		
		String s1="level";
		System.out.println(IsPalindrome(s1));
		System.out.println(IsPalindrome("Ankita"));

	}
}
