package in.sll;

public class MyLinkedList {
	private Node head;
	private Node tail;
	int size = 0;

	public void add(int value) {
		Node node = new Node(value);
		if (head == null) {
			head = node;
			tail = node;
			size++;
			return;
		}
		tail.next = node;
		tail = node;
		size++;

	}

	public void InsertFirst(int value) {
		Node node = new Node(value);
		node.next = head;
		head = node;
		size++;

	}

	public void InsertLast(int value) {
		Node node = new Node(value);
		tail.next = node;
		tail=node;
		size++;

	}
	public void remove(int index ) {
		if(index<-1 || index>=size) {
			throw new IndexOutOfBoundsException();
		}
		if(index==0) {
			head=head.next;
			size--;
			return;
		}
		 Node temp=head;
		 for(int i=1;i<index;i++) {
			 temp=temp.next;
		 }
		 temp.next = temp.next.next;
		    size--;
	}

	public void add(int value, int index) {
		if(index<-1 || index>size) {
			throw new IndexOutOfBoundsException();
		}
		if (index == 0) {
			InsertFirst(value);
             return;
		}
		if(index==size) {
			InsertLast(value);
			return;
		}
		  Node temp=head;
		  for(int i=1;i<index;i++) {
			  temp=temp.next;
		  }
		  Node node=new Node(value, temp.next);
		  temp.next=node;
		  size++;
	}
     	public int Size() {
     		return size;
		
	}

	public void display() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.value + " ==> ");
			temp = temp.next;
		}
		System.out.println("END");
	}

	public class Node {
		int value;
		Node next;

		public Node(int value) {
			this.value = value;
		}

		public Node(int value, Node next) {

			this.value = value;
			this.next = next;
		}

	}

}
