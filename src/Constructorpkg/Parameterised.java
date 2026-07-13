package Constructorpkg;

public class Parameterised 
{
	int a;
	String name;

	// Parameterized constructor
	// accessmodifier constructorname(params/args){

	public Parameterised(int b, String n) 
	{
		a = b;
		name = n;
	}

	public void display() // Normal method
	{
		System.out.println("Value of a is " + a);
		System.out.println("Value of name is " + name);
	}

	public static void main(String[] args) 
	{

		Parameterised obj = new Parameterised(1, "Prince");
		obj.display();

	}

}
