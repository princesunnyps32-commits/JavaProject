package Polymorphism;

public class Shapes 
{
	public void area(int a) 
	{
		System.out.println("Area of square = " + (a * a));
	}

	public void area(int a, int b) 
	{
		System.out.println("Area of rectangle = " + (a * b));
	}

	public void area(int a, double b) 
	{
		System.out.println("Area of triangle = " + (.5 * a * b));
	}

	public static void main(String[] args) 
	{
		Shapes obj = new Shapes();
		obj.area(5);
		obj.area(5, 2);
		obj.area(3, 5.5);

	}

}
