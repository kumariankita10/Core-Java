package array_Ramana;

//Print vowels Present in the given Array
public class Qus12 {

	public static void main(String[] args) {
		char[] arr = { 'a', 'f', 'c', 'd', 'e', 'i', 'u' };
		System.out.println("Vowels Present in thus Array is:");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 'a' || arr[i] == 'e' || arr[i] == 'i' || arr[i] == 'o' || arr[i] == 'u') {
				System.out.print(arr[i]+" ");

			}

		}

	}

}
