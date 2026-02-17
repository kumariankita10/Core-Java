package in.sll;

public class TestLinkedList {

	public static void main(String[] args) {
		MyLinkedList l = new MyLinkedList();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		l.InsertFirst(5);
		l.InsertLast(80);
		l.add(25, 3);
		l.display();
		l.remove(3);
		l.display();
//		l.Size();
//		l.display();

	}

}
