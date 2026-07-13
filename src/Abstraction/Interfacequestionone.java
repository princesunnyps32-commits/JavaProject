package Abstraction;

interface Basicanimals 
{
	abstract public void eat();

	abstract public void sleep();
}

class Monkey 
{
	public void jump() 
	{
		System.out.println("Jump method");
	}
}

class Human extends Monkey implements Basicanimals 
{

	@Override
	public void eat() 
	{
		System.out.println("Eat method");

	}

	@Override
	public void sleep() 
	{
		System.out.println("Sleep method");

	}
}

public class Interfacequestionone 
{

	public static void main(String[] args) 
	{
		Human obj = new Human();
		obj.eat();
		obj.sleep();

	}

}
