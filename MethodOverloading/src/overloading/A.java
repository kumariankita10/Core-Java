package overloading;

class A {
  void add() {
	  System.out.println(50+50);
  }
}
  class B extends A{
	  void add(int x) {
		  System.out.println(20+30);
		  
	  }
  }
   class Main{
	   public static void main(String[] args) {
		  A a=new A();
		  a.add();
		 
		  B b=new B();
		  b.add(10);
		  
		  
		  
	   }
   
  }
