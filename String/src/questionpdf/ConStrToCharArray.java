package questionpdf;
import java.util.Arrays;
//Convert String to Chararray Without build in function

public class ConStrToCharArray {

	public static void main(String[] args) {
		String str="Ankita";
		char[] arr=new char[str.length()];
		for(int i=0;i<str.length();i++) {
			arr[i]=str.charAt(i);
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
			
		}
		
	}	

}
