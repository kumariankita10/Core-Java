package com.multithreading;

class MyThread extends Thread {
	@Override
	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println("MyThread:" + i);
		}
	}
}

public class Test1 {

	public static void main(String[] args) throws InterruptedException {
		MyThread t = new MyThread();//new thread is created
		t.start();//new Thread is started
         
		for (int i = 1; i <= 10; i++) {
			Thread.sleep(1000);
			System.out.println("Main:" + i);
		}

	}

}
