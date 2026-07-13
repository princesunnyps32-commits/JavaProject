package Inheritanceprgrm;

class Parent 
{
	int a = 10;

	public void parentmethod() 
	{
		System.out.println("Parent method");
	}
}

class Child extends Parent 
{
	public void childmethod() 
	{
		System.out.println("Child method");
	}
}

public class Singleinheritance 
{
	public static void main(String[] args) 
	{
		Child obj = new Child();
		System.out.println(obj.a); // calling parent cls variable using child cls object
		obj.parentmethod(); // calling parent cls method using child cls object
		obj.childmethod();
	}

}
