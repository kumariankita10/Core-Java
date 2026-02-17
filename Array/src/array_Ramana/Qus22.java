package array_Ramana;

//Find 2nd Largest Element
public class Qus22 {

	public static void main(String[] args) {
		int[] arr = { 12, 2, 3, 4 , 3, 2, };
		int largest = arr[0];
		int SecondLargest = arr[1];

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				SecondLargest = largest;
				largest = arr[i];

			}else if(arr[i]<largest && arr[i]>SecondLargest){
				SecondLargest=arr[i];
			}
		}

		System.out.println(SecondLargest);

	}

}
