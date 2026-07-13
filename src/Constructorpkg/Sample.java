package Constructorpkg;
//default constructor program
public class Sample 
{
	int a;
	String name;
	
	public void display() 	//Normal method
	{
		System.out.println("Value of a = " + a);
		System.out.println("Value of name is " + name);
	}

	public static void main(String[] args) 
	{
		Sample obj = new Sample(); 	//Here Sample() is a default constructor
		obj.display();
		

	}

}
