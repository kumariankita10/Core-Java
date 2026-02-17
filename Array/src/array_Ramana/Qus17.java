package array_Ramana;

/*17. Write a Java program to find the maximum occured element in a given array.
Input-(1,2,3,4,3,5,3,6,3;} Output-{3-4} */
public class Qus17 {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,3,5,3,6,3};
		 int max_count=0;
		 int max_element=arr[0];
		for(int i=0;i<arr.length;i++) {
			int count=0;
			for(int j=0;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					count++;
					
				}
			}
			if(count>max_count) {
				max_count=count;
				max_element=arr[i];
			}
		}
		System.out.println("The maximum occured element in a given array:"+max_element+"-"+max_count);
		
	}
}
	