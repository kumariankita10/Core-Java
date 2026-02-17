package aarray;

public class Min2D {

	public static void main(String[] args) {
		int [][] arr= {{10,20,30},
				       {40,50,60},
			           {70,80,5}
		 };
		 int min=arr[0][0];
		 for(int i=0;i<arr.length;i++) {
			 for(int j=0;j<arr[i].length;j++) {
				 min=arr[i][j];
			 }
			 
		 }
		   System.out.println("Minimum element is:"+min);

	}

}
