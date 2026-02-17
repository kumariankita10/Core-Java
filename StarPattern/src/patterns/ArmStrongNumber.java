package patterns;

public class ArmStrongNumber {
	public static void main(String[] args) {
		int num =153;
		if(isArmStrong(num)) {
			System.out.println( num +" is ArmStrong Number ::");
		}
		
	}
	public static boolean isArmStrong(int num) {
		int sum=0;
		int count =0;
		int temp =num;
		while(num >0) {
			count ++;
			num /=10;
		}
		num = temp;
		while(num >0) {
			int d = num % 10;
		sum += Math.pow(d, count);
		num /=10;
		}
		if(temp != sum) {
			return false;
		}
		return true;
	}

}
