package array_Ramana;
//Square of each element input -1,2,3,4,5  output -1,4,9,16,25
public class Qus19 {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		for(int i=0;i<arr.length;i++) {
			int square=arr[i]*arr[i];
			System.out.print(square+" ");
		}
		

	}

}
