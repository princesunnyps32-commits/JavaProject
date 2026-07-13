package Abstraction;

interface Bikes 
{
	abstract public void speed();

	abstract public void accelaration();
}

interface Bikedetails 
{
	abstract public void details();
}

class Himalaya implements Bikes, Bikedetails // Multiple inheritence. Child class derived from 2 parent class
{

	@Override
	public void details() 
	{
		System.out.println("Himalaya");

	}

	@Override
	public void speed() 
	{
		System.out.println("Himalaya speed");

	}

	@Override
	public void accelaration() 
	{
		System.out.println("Himalaya accelaration");

	}

}

public class Multipleinheritence 
{

	public static void main(String[] args) 
	{
		Himalaya obj = new Himalaya();
		obj.accelaration();
		obj.speed();
		obj.details();

	}

}
