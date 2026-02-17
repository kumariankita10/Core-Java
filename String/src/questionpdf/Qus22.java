package questionpdf;
/*Q22: write a java program to print words in a given string, 
input: “Java Is Very Easy” 
Output: Java 
Is 
Very 
Easy */

public class Qus22 {

	public static void main(String[] args) {
		String str="Java is Very Easy";
		String[] str1=str.split(" ");
	      for(int i=0;i<str1.length;i++) {
	    	  System.out.println(str1[i]); 
	    	 }

	}

}
