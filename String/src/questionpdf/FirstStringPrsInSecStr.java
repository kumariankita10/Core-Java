package questionpdf;
import java.util.Scanner;

//Write a java program to check first string present in second string
 public class FirstStringPrsInSecStr {
//
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.print("Enter First String:");
//		String str=sc.nextLine();
//		System.out.print("Enter Second String:");
//		String str1=sc.nextLine();
//		System.out.println(str1.contains(str));
//		sc.close();
//		
//
//	}
	static boolean isPresent(String str,String str1) {
		return str1.contains(str);
		
	}
	public static void main(String[] args) {
		System.out.println(isPresent("Ankita","Ankita Singh"));
//		System.out.println(isPresent(str,str1));	
		
	}
	  

}
