package in.basics;

public class Student2 {
	int id;
	String name;

	public Student2(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public static void main(String[] args) {
		//
		Student2 s1 = new Student2(1, "Ankita");
		Student2 s2 = new Student2(2, "Mohan");
        System.out.println(s1.id +" --" +s1.name);
	}

}
