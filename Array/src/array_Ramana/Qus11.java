package array_Ramana;

public class Qus11 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6, 8, 7, 11, 13, 9 };
		System.out.println("Prime Number Presnet in this array is :");

		for (int i = 0; i < arr.length; i++) {
			int n = arr[i];
			int flag = 0;
			if (n <= 1) {
				continue;
			}

			for (int j = 2; j <= n / 2; j++) {

				if (n % j == 0) {
					flag = 1;
					break;

				}
			}
			if (flag == 0) {
				System.out.print(n + " ");
			}

		}
	}
}
