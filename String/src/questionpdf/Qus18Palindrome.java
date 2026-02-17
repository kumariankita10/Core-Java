package questionpdf;
//Q18: write a java program to print palindrome words in a 
//string?

public class Qus18Palindrome {
	public static void main(String[] args) {
		String str="level";
		
//		char[]arr=str.toCharArray();
//		
//		 for(int i=0;i<arr.length/2;i++) {
//			 int j=str.length()-1-i;
//				
//				 if(arr[i]!=arr[j]) {
//					 System.out.println("Not palindrome");
//				     return;
//				 }
//			 }
//		     System.out.println(" palindrome");
//		     
//			
		String rev=""; 
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
	 }
		  if(str.equals(rev)) {
			  System.out.println("Palindrome");
		  }else {
			  System.out.println("Not Palindrome");
		  }
		 
		 }
	
		 
	}

				
		
		 



