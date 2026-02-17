package questionpdf;
/*write a java program for initcap of string input: 
india that is bharat output: India That Is Bharat */

public class Qus16 {

	public static void main(String[] args) {
	String str="india that is bharat";
	String result="";
	boolean startWord=true;
	
	for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
		if(ch==' ') {
			result+=ch;
			startWord=true;
		}else {
			if(startWord){
				result+=Character.toUpperCase(ch);
				startWord=false;
			}else {
				result+=Character.toLowerCase(ch);
			}
		}
	}
	System.out.println(result);


	}

}
