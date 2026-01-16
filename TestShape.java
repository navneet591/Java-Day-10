public class TestShape 
{
	public static void main(String[] args) 
	{
		Shape sh = new Circle(10);
		sh.calculateArea();
		sh = new Rectangle(100, 30);
		sh.calculateArea();
	}
}
