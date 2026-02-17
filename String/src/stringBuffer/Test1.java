package stringBuffer;

public class Test1 {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("Ankita");
		//Modifying Object
		sb.append("Singh");
		System.out.println(sb);
		System.out.println(sb.reverse());
		System.out.println(sb.replace(0,5,"Singh"));
		System.out.println(sb.capacity());
		}

}
