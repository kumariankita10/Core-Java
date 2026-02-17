package stack.Arraylist;

import java.util.Arrays;

public class Stack {
	
	private Object[] arr;
	private int size=0;
	      
	public Stack() {
		arr=new Object[5];
		
	}
	public void grow() {
		Object[] temp=new Object[arr.length+3];
		for(int i=0;i<arr.length;i++) {
			temp[i]=arr[i];
		}
		arr=temp;
	}
	
	public void push(int value) {
	     if(arr.length==size) {
	    	 grow();
	     }
	     arr[size]=value;
	     size++;
	}
	
	public int pop() {
		if (isEmpty()) {
			throw new RuntimeException("Stack is empty");
	  }
		int key= (int)arr[size-1];
		arr[size-1]=null;
		size--;
		return key;
		
	}
	
	public int peek() {
		if(isEmpty()) {
			throw new RuntimeException();
		}
		return (int) arr[size-1];
	}
	
	public boolean isEmpty() {
		return size==0;
	}
	 public int size() {
		 return size;
	 }
	 @Override
	 public String toString() {
	 return Arrays.toString(arr);
	 
	 }
	}
