package questionpdf;
//Q14: input: helloworld output: he121w2r3d?
public class Qus14 {

	public static void main(String[] args) {
		String str="helloworld ";
		String result=" ";
		int[] frequency=new int[256];
	
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(frequency[ch]==0) {
				result+=ch;
				
			}
			else {
				result=result+frequency[ch];
			}
			frequency[ch]++;
		}
		System.out.println(result);
		
		
		
	}

}
