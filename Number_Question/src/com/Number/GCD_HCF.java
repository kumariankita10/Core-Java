package com.Number;

public class GCD_HCF {

	public static void main(String[] args) {
		int n1=40;
		int n2=20;
		int gcd = 0;
		for(int i=1;i<=n2;i++) {
			if(n1%i==0 && n2%i==0) {
				gcd=i;
			}
			
		
		}
		 System.out.println("GCD Of 10 and 20 is:"+gcd);
		

	}

}
