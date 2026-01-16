public class Rectangle extends Shape 
{
	private int length, breadth;
	public Rectangle(int length, int breadth)
	{
		this.length = length;
		this.breadth = breadth;
	}
	public void calculateArea()
	{
		int area = length * breadth;
		System.out.println("Area of Rectangle is: "+area);
	}
}
