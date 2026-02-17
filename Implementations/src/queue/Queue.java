package queue;

public class Queue {
	private Object[] arr;
	private int size=0;
	
	public Queue() {
		arr=new Object[5];
		
	}
	public void grow() {
		Object[]temp=new Object[arr.length+3];
		for(int i=0;i<arr.length;i++) {
			temp[i]=arr[i];
		}
		arr=temp;
	}
	 public void add(int value) {
		 if(arr.length>=size) {
			 grow();
		 }
		 arr[size]=value;
		 size++;
	 }
	 public int pool(int index) {
		 if(isEmpty()) {
			 throw new RuntimeException();
		 }
		 for(int i=1;i<size())
	 }
	  

}
