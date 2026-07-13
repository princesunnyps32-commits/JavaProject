package Methodpkg;

public class Methodsprgm 
{

	int a = 10, b = 5, c = 0;
	// Methods without returntype and parameter

	public void add() 
	{
		c = a + b;
		System.out.println("Method 1 results: " + c);

	}

	// Method with return type and without parameter

	public int sub() 
	{
		c = a - b;
		return c;  //Return keyword should be add when we use returntype
	}
	
	
	//Method with parameter and without returntype
	
	public void mul(int x, int y)
	{
		c=x*y;
		System.out.println(c);
	}
	
	//Method with parameter and returntype
	
	public double div(double p, double q)
	
	{
		double res = p/q;
		return res;
	}
	

	public static void main(String[] args) 
	{
		// classname obj_ref name = classname()
		Methodsprgm obj = new Methodsprgm();
		obj.add();
		
//		System.out.println(obj.sub());
		int result = obj.sub();
		System.out.println("Method 2 results: " + result);
		
		obj.mul(4,5);
		double res = obj.div(20, 2);
		System.out.println("Method 4 result: " + res);

	}
}
