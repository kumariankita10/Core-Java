package in.str;

public class PalindromePos {

	public static void main(String[] args) {
		String s="madam";
		for(int i=0;i<s.length();i++) {
			for(int j=i+1;j<=s.length();j++) {
				String s2 = s.substring(i, j);
				if(s2.length()>1 && isPalindrome(s2)) {
					System.out.println(s2);
				}
			}
		}
		
		
		
		
	}

	public static boolean isPalindrome(String s) {
		String rev = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}
		if (s.equals(rev)) {
			return true;
		}
		return false;

	}

}
