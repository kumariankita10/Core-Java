package abstraction;

abstract class A{
static int x=10;
abstract void add(int a,int b);

}

 class B extends A{
	@Override
	void add(int a,int b) {
		System.out.println(10+20);
		//System.out.println(x);
	}
}
 class AbstractExample {
    public static void main(String[] args) {
	    A a=new B();
		a.add(10,20);
		System.out.println(A.x);
		
	}

}
