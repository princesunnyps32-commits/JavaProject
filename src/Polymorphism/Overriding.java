package Polymorphism;

class Parent 
{
	public void education() 
	{
		System.out.println("Btech");
	}
}

class Child extends Parent 
{

	@Override
	public void education() 
	{
		System.out.println("BCA");
		super.education(); 	//Calling parent class method
	}

}

public class Overriding 
{

	public static void main(String[] args) 
	{
//		Parent obj = new Parent();
//		obj.education();

		Child obj1 = new Child();
		obj1.education();

	}

}
