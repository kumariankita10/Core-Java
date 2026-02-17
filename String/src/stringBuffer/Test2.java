package stringBuffer;
//Difference between String and String Buffer

public class Test2 {

	public static void main(String[] args) {
		String s1="Ankita";
		s1.concat("Singh");//here it cant be modify in same object because string is immutable 
		System.out.println(s1);
		
		StringBuffer sb=new StringBuffer("Ankita");
		sb.append("Singh");
		System.out.println(sb);
	

	}

}
