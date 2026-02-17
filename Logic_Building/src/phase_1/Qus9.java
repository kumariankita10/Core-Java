package phase_1;

import java.util.Scanner;

//Take a character and check if it’s a vowel or consonant
public class Qus9 {

	public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 System.out.print("Enter Character:");
	 char ch=sc.next().charAt(0);
	 if((ch=='a' && ch=='e' && ch=='i' && ch=='o' && ch=='u') || (ch=='A' && ch=='E' && ch=='I' && ch=='O' && ch=='U')){
		 System.out.println("Character is Vowel");
	 }else {
		 System.out.println("Character is consonant ");
	 }

	}

}
