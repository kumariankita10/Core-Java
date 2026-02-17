package array_Ramana;
//Find Smallest Element in the given array
public class Qus21 {

	public static void main(String[] args) {
		int[] arr= {2,3,5,6,1,7};
		int Smallest_ele=arr[0];
		for(int i=0;i<arr.length;i++) {
			
				if(arr[i]<Smallest_ele) {
					Smallest_ele=arr[i];
				}
			}
        System.out.println(Smallest_ele);
	}

}
