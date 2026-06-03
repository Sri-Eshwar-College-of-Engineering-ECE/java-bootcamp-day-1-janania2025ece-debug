
public class Rectangle {

	public
	int length = 10;
	int breadth = 5;
	public void findArea()
	{
		int area = length * breadth;
		System.out.println("Length: " + length + "\n" + "Breadth: " + breadth + "\n" + "Area: " + area);
	}
	public static void main(String[] args) {
		Rectangle rectangle = new Rectangle();
		rectangle.findArea();
	}

}
