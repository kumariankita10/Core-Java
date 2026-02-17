package com.singleton;

public class Demo {
	private static Demo x;
	private Demo() { 
	System.out.println("Singleton object created"); 
	}
	public static Demo getInstance() {
		if(x==null) {
			x=new Demo();
		}
		return x;
	}
	public static void main(String[] args) {
		Demo d1=x.getInstance();
		Demo d2=x.getInstance();
		System.out.println(d1==d2);
	}
	

}

