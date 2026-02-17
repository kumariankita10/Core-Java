package exceptionhand;

public class Vote {

	public static void main(String[] args)  {
		int age=13;
		if(age>=18) {
			System.out.println("eligible to vote");
		}
		else {
			try {
			throw new InvalidAgeException("invalid age");
			}
			catch(Exception e) {
				System.out.println(e.getMessage());
			}
			
			
		}
		  System.out.println("Nothing");
		

	}

}
      class InvalidAgeException extends Exception {
         private String m;
    	  
    	   InvalidAgeException(String m){
    		   this.m=m;
    	   }
    	   @Override
    	   public String getMessage() {
    		   return m;
    		   
    	   }
    	   
    }
