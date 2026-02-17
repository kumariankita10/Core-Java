package stackImplementation;
public class Stack {
   Node first;
   int count=0;
   public void push(Object e) {//add the element
	   Node n=new Node(e);
	   if(first==null) {
		   first=n;
		   count++;
		   return;
	   }
	   n.next=first;
	   first=n;
	   count++;
	   return;
   }
    public Object pop(){
    	Object key=first.ele;
    	first=first.next;
    	count--;
    	return key;
  }
    public Object peek() {
    	return first.ele;
    }
     public int size() {
    	 return count;
     }
     public boolean isEmpty() {
    	 return count==0;
    	 
     }
   @Override
   public String toString() {
       String result = "";
       Node curr = first;
       while (curr != null) {
           result = result + curr.ele + " ";
           curr = curr.next;
       }
       return result;
   }
	
}
