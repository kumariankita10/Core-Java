package questionpdf;

//Input "easy very is java"  Output-"java is very easy"
public class Qus21 {

	public static void main(String[] args) {
		/*
		 String str = "easy very is java"; String[] s = str.split(" ");
		 
		  for (int i = s.length - 1; i >= 0; i--) { System.out.print(s[i]+" ");
		 
		 }
		 */
		// Without Using Split Method

		String str = "Java is Very Easy";
		String str2 = " ";
		for (int i = str.length() - 1; i >= 0; i--) {
			char ch = str.charAt(i);

			if (ch == ' ') {
				System.out.print(str2 + " ");
				str2 = " ";
			} else {
				str2 = ch + str2;
			}
		}
		System.out.println(str2);

	}

}
