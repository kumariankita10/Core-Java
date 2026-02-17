package basics;
import java.util.*;
/*Q-1) Write a java program to read shoes brand name from keyboard, based on brand 
name print brand slogan like below
Nike -> Just do it
Adidas -> Impossible is nothing
Puma -> Forever Faster
Reebok -> I Am What I Am */

public class Test4 {

	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		String brand=sc.nextLine();
		
//		switch(brand) {
//		case "nike":  System.out.println("-> Just do it");
//		break;
//		case "Adidas":  System.out.println("-> Impossible is nothing");
//		break;
//		case "Puma":  System.out.println("-> Forever Faster");
//		break;
//		case "Reebok":  System.out.println("->I Am What I Am ");
//		break;
//		default:
//			System.out.println("Invalid brand");
//		}
		if(brand=="nike") {
			 System.out.println("-> Just do it");
		}
		else if(brand=="adidas") {
			System.out.println("-> Impossible is nothing");
		}
		else if(brand=="Puma") {
			System.out.println("-> Forever Faster");
		}
		else if(brand=="Reebok") {
			System.out.println("->I Am What I Am ");
		}
		else {
			System.out.println("Invalid brand");
		}
		sc.close();
	}

}
