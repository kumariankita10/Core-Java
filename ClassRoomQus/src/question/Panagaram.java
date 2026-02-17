package question;

public class Panagaram {

	public static void main(String[] args) {
		System.out.println(isPanagram("Abddefghijklmnopqrstuvwxyz"));

	}

	public static boolean isPanagram(String s) {
		s = s.toLowerCase();
		if (s.length() < 26)
			return false;

		for (char ch = 'a'; ch <= 'z'; ch++) {
 			if (!s.contains(ch +"")) {
				return false;
		 }
		}
			     return true;
        

	}
}
