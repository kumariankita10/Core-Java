package array_Ramana;

public class Qus23 {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 1, 3, 2, 4 };
		int smallest = arr[0];
		int second_Smallest = arr[1];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < smallest) {
				smallest = arr[i];
				second_Smallest = smallest;
		}
			else if(arr[i]> smallest && arr[i]<second_Smallest) {
				second_Smallest=arr[i];
			}

		}
		System.out.println("The Second Smallest Element in the Given Array is:"+second_Smallest);

	}

}
