package toString;

public class Circle {
	int radius;

	public Circle(int radius) {
		this.radius=radius;
	}	
		
	
    @Override
	public String toString() {
		return "Circle[radius="+ radius +"]";
   }
  
	public static void main(String[] args) {
		Circle c=new Circle(10);
		System.out.println(c.toString());
		
	}
}


