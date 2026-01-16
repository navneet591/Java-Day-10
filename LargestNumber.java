public class LargestNumber 
{
	public static int getMax(int x, int y)
	{
		if(x > y)
			return x;
		else
			return y;
	}
	public static int getMax(int x, int y, int z)
	{
		if(x > y && x > z)
			return x;
		else if(y > z)
			return y;
		else
			return z;
	}
	public static float getMax(float x, float y)
	{
		if(x > y)
			return x;
		else
			return y;
	}
	public static float getMax(int x, float y)
	{
		if(x > y)
			return x;
		else
			return y;
	}
	public static float getMax(float x, int y)
	{
		if(x > y)
			return x;
		else
			return y;
	}
}
