package Abstraction;

interface Bike 
{
	abstract public void accelerate();

	public void speed(); // interface are by default so keyword abstarct and public are optional

}

class Dominar implements Bike 
{
	@Override
	public void accelerate() 
	{
		System.out.println("Dominar accelerate");

	}

	@Override
	public void speed() 
	{
		System.out.println("Dominar speed");

	}
}

public class Interface 
{

	public static void main(String[] args) 
	{
		Dominar obj = new Dominar();
		obj.accelerate();
		obj.speed();

	}

}
