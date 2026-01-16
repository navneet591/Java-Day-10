public class BB extends AA 
{
	//Overriding performTask method of class AA
	public void performTask(int x, int y)
	{
		int res = x * y;
		System.out.println(res);
	}
	//Overloading performTask method
	public void performTask(int x, int y, int z)
	{
		int res = x * y  * z;
		System.out.println(res);
	}
	public static void main(String[] args) 
	{
		BB obj = new BB();
		obj.performTask(90, 10);
	}
}
