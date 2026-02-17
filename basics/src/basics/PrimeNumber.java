package basics;


public class PrimeNumber {
	public static void main( String[] args) {
		
			int n=15;
			if(n<2) {
				System.out.println("Not a Prime number");
				return;
			}
			for(int i=2;i<=n/2;i++) {
				if(n%i==0) {
					System.out.println("Not a prime number");
					return;
				}
			}
			System.out.println("Prime Number");
			
			
			
		}
		

	}


