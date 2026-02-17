package overloading;

 class C {
			 
    public static void add() {
	    System.out.println(10+20);
  }
      public static void add(int a,int b) {
          System.out.println(20+30);
   }
      public static void add(double d) {
	        System.out.println(20.0+30.0);
	   }
 }
 
  class Test{
	public static void main(String[] args) {
		C.add();
		C.add(10,20);
		C.add(10.0);
		

}
  }


