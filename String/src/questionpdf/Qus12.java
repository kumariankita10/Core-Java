package questionpdf;
//2: write a java program to maximum occurrence character 
//and its count in a string? 
//Input: ramana output: a=3?

public class Qus12 {
	public static void main(String[] args) {
		String str="Ankitasingh";
		int[] character=new int[256];
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			character[ch]++;
		}
		char maxOccurChar=' ';
		int maxCount=0;
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(character[ch]>maxCount) {
				maxCount=character[ch];
				 maxOccurChar=ch;
			}
			
		}
		System.out.println(maxCount);
		System.out.println(maxOccurChar);
	
		
	}

}
