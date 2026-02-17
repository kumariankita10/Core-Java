package array_Ramana;
//Count Number of 0 present in the given Array
public class Qus13 {

	public static void main(String[] args) {
		int[] arr= {1,0,3,0,5,6,0};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				count++;
			}
			
		}
		System.out.println("Number of Zero present in this given Array is:"+count);
		
		

	}

}
