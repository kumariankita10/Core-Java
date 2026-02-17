package methods;

public class Q1_add {
	static void sum( int a,int b) {//static methods
		 System.out.println("Sum of two number by using static methods :"+(a+b));
	}
		void sum1(int c,int d){//non static methods
			System.out.println("Sum of two number by using non static methods:"+(c+d));
		}
	
		
	
	public static void main(String[] args) {
		Q1_add a=new Q1_add ();//create object for non static methods 
		a.sum1(10,20);//call non static methods
		Q1_add.sum(10,20);//call static methods 
	}

}
