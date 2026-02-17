package queue;
import java.util.Queue;
import java.util.LinkedList;

public class Test2 {

	public static void main(String[] args) {
		Queue q=new LinkedList();
		q.add(10);
		q.add(20);
		q.add(40);
		q.add(50);
		
		while(!q.isEmpty()) {
		    System.out.println(q.poll());
			System.out.println(q.peek());
			
		}
		 System.out.println(q.isEmpty());
		
		

	}

}
