package question;

public class NumberToString {

	public static void main(String[] args) {
		int num=89786543;
		convert(num/10000000," Crore ");
		convert((num/100000)%100," Lakhs ");
		convert((num/1000)%100," Thousand ");
		convert((num/100)%10," Hundred ");
		convert((num%100),"");

	}
	public static void convert(int num,String s) {
		String [] one= {" ","One","Two","Three","Four","Five","Six","Seven","Eight","Nine","Ten","Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen" ,"Nineteen"};
		String [] two= {" "," ","Twenty","Thirty","Forty","Fifty","Sixty","Seventy","Eighty","ninety"};
			 if(num<=19)	{
				 System.out.print(one[num]);
			 }else {
				 System.out.print(two[num/10]+" "+one[num%10]);
			 }
				 if(num!=0) {
					 System.out.print(s);
				 }
			 }
		}
		
	


