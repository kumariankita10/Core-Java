package in.str;

public class First_Repeated_character {

	public static void main(String[] args) {
		String str="ankita";
		 char[] ch=str.toCharArray();
		   boolean match=false;
		 for(int i=0;i<str.length();i++) {
			 for(int j=i+1;j<str.length();j++) {
				 if(ch[i]==ch[j]) {
					 System.out.println(ch[i]);
					 match=true;
					  return;
				 }
			 }
                
		 }
		   System.out.println("Character Not Found:");
	}

}
