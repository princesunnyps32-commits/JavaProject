package Constructorpkg;

public class Constructorthis 
{
	int accnum; //Values passed from line 10
	String name; //Values passed from line 11

	public Constructorthis(int accnum, String name)  //Parameterised constructor
	{
		this.accnum = accnum; // this.instance variable name = parameter name //values is passed from line 8
		this.name = name; 	//values is passed from line 8
	}

	public void display() 	//Normal method
	{
		System.out.println("AcNum: " + accnum);
		System.out.println("Name " + name);
	}

	public static void main(String[] args) 
	{
		Constructorthis obj = new Constructorthis(7, "Hello");
		obj.display();

	}

}
