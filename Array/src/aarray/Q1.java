package aarray;

public class Q1 {
   public static void main(String[] args) {
	   boolean found=false;
		String[] name= {"Ankita","Priyanka","Neha"};
		for(int i=0;i<name.length;i++) {
			if(name[i].charAt(0)=='A') {
				System.out.println(name[i]);
				found=true;
			}
		}
		if(!found) {
			System.out.println("No Name is Starting with A");
		}
		

	}

  

}
