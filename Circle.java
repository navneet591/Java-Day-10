public class Circle extends Shape 
{
	private static final float PI = 3.14f;
	private int radius;
	public Circle(int radius)
	{
		this.radius = radius;
	}
	public void calculateArea()
	{
		double area = PI * radius * radius;
		System.out.println("Area of Circle is: "+area);
	}
}
