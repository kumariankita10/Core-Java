package questionpdf;
//input: “AssmnAN” output: A=2, A=3, m=1, n=1, N=1?

public class Test3 {

	public static void main(String[] args) {
		String str="AssmnAN";
		//char ch='A';
		
		int count=0;
		for(int i=0;i<str.length();i++) {
			char ch1=str.charAt(i);
			for(int j=0;j<str.length();j++) {
			if(str.charAt(i)==str.charAt(i+1)) {
				count++;
				return;
			}
	}
			
		}
		System.out.println("A"+"="+count);
				
		
		
	}

}
