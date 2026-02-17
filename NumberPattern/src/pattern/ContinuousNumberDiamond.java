package pattern;

public class ContinuousNumberDiamond {

	public static void main(String[] args) {
		int num=1;
		for(int i=1;i<=4;i++) {
			for(int j=i;j<=4-1;j++) {
				System.out.print(" ");	
		  }
		      for(int j=1;j<=i;j++) {
		    	  
			     System.out.print(num+" ");
			     num++;
		}
		      System.out.println();
	}
		
		for(int i=3;i>=1;i--) {
			for(int j=i;j<=4-1;j++) {
				System.out.print(" ");
			}
			 int start = 1 + (i * (i - 1)) / 2;
			for(int j=1;j<=i;j++) {
				System.out.print(start+" ");
			     start++;
			}
			System.out.println();
		}

	}
}


