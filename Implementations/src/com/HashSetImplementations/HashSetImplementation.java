package com.HashSetImplementations;

public class HashSetImplementation {
	Node[]a=new Node[10];
	int count=0;
	public int size=0;
	public int size() {
		return count++;
	}
	public boolean add(Object ele) {
		Node n=new Node(ele);
		int index=Math.abs(ele.hashCode()%a.length);
		 
		if(a[index]==null) {
			a[index]=n;
			count++;
			return true;
		 }
		  Node curr=a[index];
		  Node temp=null;
		  while(curr!=null){
			  if(curr.ele.equals(ele))
				  return false;
			  temp=curr;
			  curr=curr.next;
		  }
		  
		  temp.next=n;
		  count++;
		  return true;
	  } 
	  public void display() {
		  for(int i=0;i<a.length;i++) {
			  Node curr=a[i];
			  while(curr!=null) {
				  
				  
		  }
		  
	  }
		
	}
	

}
