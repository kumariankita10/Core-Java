package questionpdf;
//2) Write a java program to reverse a String

public class Test2 {

	public static void main(String[] args) {

		String str="Ankita";
		String reverse="";
		for(int i=0;i<str.length();i++) {
			reverse=str.charAt(i)+reverse;
	}
		System.out.println(reverse);
	}

}
