package Polymorphism;

public class Overloading 
{
	public void add()
	{
		System.out.println("Method 1");
	}
	public void add(int a)
	{
		System.out.println("Method 2 = " + a);
	}
	public void add(int a, int b)
	{
		System.out.println("Method 3 = " + (a+b));
	}
	public void add(int a, double b)
	{
		System.out.println("Method 4 = " + (a+b));
	}
	public void add(double a, int b)
	{
		System.out.println("Method 5 = " + (a+b));
	}

	public static void main(String[] args) 
	{
		Overloading obj = new Overloading();
		obj.add();
		obj.add(5);
		obj.add(3, 5);
		obj.add(5, 4.5);
		obj.add(5.5, 2);

	}

}
