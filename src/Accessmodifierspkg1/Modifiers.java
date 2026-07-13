package Accessmodifierspkg1;

public class Modifiers 
{
	private int a = 5; // Private variable cannot be accessed outside the package
	int b = 10; // Default access modifier
	protected int c=15; 	//Protected access modifier
	public int d=20;

	public static void main(String[] args) 
	{
		Modifiers obj = new Modifiers();
		System.out.println("Private variable " + obj.a);
		
		System.out.println("Default variable " + obj.b);
		
		System.out.println("Protected variable " + obj.c);
		
		System.out.println("Public variable " + obj.d);
	}
}