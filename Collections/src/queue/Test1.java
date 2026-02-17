package queue;
import java.util.Queue;
import java.util.ArrayDeque;

public class Test1 {

	public static void main(String[] args) {
	   Queue q=new ArrayDeque();
        q.add(10);
		q.add(20);
		q.add(50);
		q.add(40);
		
		while(!q.isEmpty()) {
		System.out.println(q.poll());
		}
  }

}
