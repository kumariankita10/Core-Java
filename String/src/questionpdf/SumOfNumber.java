package questionpdf;
//write a java program to print sum of number present in a 
//string?
public class SumOfNumber {

	public static void main(String[] args) {
		String str="An12k3i8ta";
		int sum=0;
	   for(int i=0;i<str.length();i++) {
		   char ch=str.charAt(i);
		if((ch>='0')&&(ch<='9')) {
			sum+=ch-'0';
		}
	}
	   System.out.println(sum);
		

	}

}
