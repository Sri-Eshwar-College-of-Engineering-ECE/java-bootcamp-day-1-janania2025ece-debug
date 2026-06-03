
public class Circle {

	public 
	int radius = 7;
	public void calculateArea()
	{
		float pi = (float) 3.14;
		System.out.println("Radius: " + radius + "\n" + "Area: " + (radius * radius * pi));
		
	}
	public static void main(String[] args) {
	Circle area = new Circle();
	area.calculateArea();
	}

}
