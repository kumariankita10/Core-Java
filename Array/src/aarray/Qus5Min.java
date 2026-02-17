package aarray;

public class Qus5Min {

	public static void main(String[] args) {
		 int arr[]= {30,40,10,50,5};
		 int min=arr[0];
		 for(int i=1;i<arr.length;i++) {
			 if(arr[i]<min) {
				 min=arr[i];
			 }
		 }
   System.out.println(min);
}

}
