package queue;
import java.util.PriorityQueue;
import java.util.Queue;


public class Test4 {

	public static void main(String[] args) {
	Queue q =new PriorityQueue(new Desc());
	 q.add(10);
	 q.add(30);
	 q.add(50);
	 q.add(20);
	 q.add(40);
	 while(!q.isEmpty()) {
	 System.out.println(q.poll());
	 }

	}

}
