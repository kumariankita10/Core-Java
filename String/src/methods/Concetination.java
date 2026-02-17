package methods;

public class Concetination {

	public static void main(String[] args) {
		
		char arr[]= {'A','N','K','I','T','A'};
		char arr1[]= {'S','I','N','G','H'};
		String s=new String(arr);
		String s1=new String(arr1);
		System.out.println(s.concat(s1));
		
        String s2="Aman";
        String s3="Singh";
        System.out.println(s2.concat(s3));
        
        String str=new String("Ashish");
        String str1=new String("Singh");
        System.out.println(str+str1);

	}

}
