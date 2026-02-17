package questionpdf;
//Write a java program to arrange a character in string
//input:"ram#123"  Output:"123#ram"
public class ArrangeCharacter {

	public static void main(String[] args) {
		String str="ankita#123";
		String digits="";
		String SpecialChar="";
		String letters="";
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			 if(ch>='0'&& ch<='9') {
				 digits+=ch;
			 }
			 else if((ch>='a' && ch<='z') ||(ch>='A' && ch<='Z')) {
			 letters+=ch;
			}else {
				SpecialChar+=ch;
			}
		}
			 System.out.println("After Arranging the character in string is:"+digits+SpecialChar+letters);
	
	}

}
