package questionpdf;
//: write a java program to print vowel character in a string

public class Qus11 {

	public static void main(String[] args) {
		String str="Ankita";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
		
			 if((ch=='a' || ch=='e' || ch=='i'|| ch=='o' ||ch=='u') ||(ch=='A' ||ch=='E'|| ch=='I'|| ch=='O'|| ch=='U')) 
			 {
	           System.out.print(ch);
			 }
		
			}
		 
	}

}
