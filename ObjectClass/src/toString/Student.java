package toString;

public class Student {
     int id;
     String name;
     
	public Student(int id,String name) {//Parameterized Constructor
		this.id=id;
		this.name=name;
	}
	@Override
	public String toString() {
		return "Student[id=" + id +",name=" + name + "]";
	}
	
       class Test{
        	public static void main(String[] args) {
        		 Student s1=new Student(101,"Ankita") ;
        		 System.out.println(s1);
        		 
        		 
         }
	
	   

	}

}
