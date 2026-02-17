package ashokit.in;
@FunctionalInterface
 interface Qus{
	 public void m1();
	 
 }
public class Qus1 {
         
	public static void main(String[] args) {
		Qus q=()->System.out.println("Ankita");
         q.m1();
	}

}
