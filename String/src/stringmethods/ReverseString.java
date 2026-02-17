package stringmethods;

public class ReverseString {

	public static void main(String[] args) {
		//String s1="Ankita";
		//char[] a=s1.toCharArray();
		//for(int i=a.length-1;i>=0;i--) {
		//for(char c:a) {
			//System.out.print(c);
		//}
		String s1="developer";
		
		 char[] a=s1.toCharArray();
		 int  i=0;
		 int j=a.length-1;
		 while(i<j) {
		    char temp=a[i] ;
		      a[i]=a[j];
		      a[j]=temp;
		       i++;
		        j--;
	 }
		 String s=new String(a);
		 System.out.println(s);
		 
}

 }
