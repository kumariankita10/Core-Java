package methods;

public class ExampleMethods {

	public static void main(String[] args) {
		String str="Ankita";
		String str1="Singh";
		System.out.println(str.length());
		System.out.println(str.charAt(3));
		System.out.println(str.concat(str1));
		System.out.println(str.toCharArray());
		System.out.println(str.contains("Anki"));
		System.out.println(str.replace("Ankita","Ankita Singh"));
		System.out.println(str.toString());
		System.out.println(str.indexOf('n'));
		System.out.println(str.substring(0,4));
		System.out.println(str.compareTo(str1));
		System.out.println(str==str1);
		
		

	}

}
