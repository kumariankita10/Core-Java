package abstraction;

public class Test1 {

	public static void main(String[] args) {
		Men m=new Shopping();
		m.login();
		m.formals();
		
		Women w=new Shopping();
		w.login();
		w.western();
		
		Kids k=new Shopping();
		k.login();
		k.toy();
		
		
	}

}
