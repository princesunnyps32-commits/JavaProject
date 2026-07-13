package Abstraction;

abstract class A 
{
	abstract public void method1(); // Abstarct method, so didn't have implementation method.

	public void normalmethods() 
	{
		System.out.println("This is normal method");
	}
}

class B extends A
{

	@Override
	public void method1() 
	{
		System.out.println("Abstract method implementation");	
	}
	
}

public class Abstractionclassprgrm 
{

	public static void main(String[] args) 
	{
		B obj = new B();
		obj.method1();
		obj.normalmethods();

	}

}
