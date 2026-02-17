package array_Ramana;

/*16. Write a Java program to count the occurrence of each element in a given array.
Input-(1,2,1,3,2,4}  Output-1-2, 2-2, 3-1, 4-1}  */
public class Qus16 {

	public static void main(String[] args) {
       int[] arr = { 1, 2, 1, 3, 2, 4 };
	   boolean[] visited=new boolean[arr.length];
	   
	     for(int i=0;i<arr.length;i++) {
	    	 if(visited[i]) {
	    		 continue;
	    	 }
	    	 int count=0;
	    	 for(int j=0;j<arr.length;j++) {
	    		 if(arr[i]==arr[j]) {
	    			 count++;
	    			 visited[j]=true;
	    			 
	    		 }
	    	 }
	    	 
	    	 System.out.println(arr[i]+"-"+count);
	     }
	     
	}

}
