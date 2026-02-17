package questionpdf;
//Write a java program to find first non-repeated character in given String

public class Qus8 {

	public static void main(String[] args) {
		String str="aabbcc";
		int count;
	
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			 count=0;
		
		for(int j=0;j<str.length();j++) {
			if(ch==str.charAt(j)) {
				count++;
			}
		}
		
		if(count==1) {
			System.out.println("First Non repeated character is:"+ch);
			return;
		} 
	}
		 System.out.println("No non repeated character Found");
}

}
