package com.ArrayListImplementations;

public class MyArrayList {
	private Object[] arr;
	private int size = 0;

	public MyArrayList() {
		arr = new Object[5];

	}
       public void grow() {
		Object[] temp = new Object[arr.length + 3];
		for (int i = 0; i < arr.length; i++) {
			temp[i] = arr[i];
		}
		arr = temp;

	}

	public void add(Object e) {
		if (arr.length == size) {
			grow();
		}
		arr[size]=e;
		size++;
				
	}

	public int size() {
		return size;
	}

	public Object get(int index)  {
		if (index < 0 || index >= size) {
		    throw new IndexOutOfBoundsException("Index out of bounds");
		}

		return arr[index];

	}
	public void remove(int index) {
		if(index<0 || index>=size()) {
			throw new IndexOutOfBoundsException();
		}
		for(int i=index+1;i<size();i++) {
			arr[i-1]=arr[i];
		}
		size--;
		arr[size]=null;
	}
	 public boolean isEmpty() {
		 return size==0;
	 }
	  public void add(int index,int value) {
		  if(index<0 || index>size()) {
				throw new IndexOutOfBoundsException();
			}
		  if(size==arr.length) {
			  grow();
		  }
		  for(int i=size()-1;i>=index;i--) {
			  arr[i+1]=arr[i];
		  }
		  arr[index]=value;
		  
		  size++;
	  }

	
		public void display() {
			System.out.print("[");
		    for (int i = 0; i < size; i++) {
		        System.out.print(arr[i]);
		        if(i<size-1) {
		        	System.out.print(", ");
		        }
		    }
		    System.out.print("]");
		    System.out.println();
		}
		
  }
	

//	@Override
//	public String toString() {
//		String result = "[";
//		for (int i = 0; i < size; i++) {
//			result += arr[i];
//			if (i < size - 1)
//				result += ", ";
//		}
//		result += "]";
//		return result;


