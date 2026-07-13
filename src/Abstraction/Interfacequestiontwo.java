package Abstraction;

interface Tvremote
{
	public void on();
	public void off();
}

interface Samsung extends Tvremote
{
	public void volume();
}

class Smarttv implements Samsung
{

	@Override
	public void on() 
	{
		System.out.println("On method");
		
	}

	@Override
	public void off() 
	{
		System.out.println("Off method");
		
	}

	@Override
	public void volume() 
	{
		System.out.println("Volume method");
		
	}
	
}

public class Interfacequestiontwo 
{

	public static void main(String[] args) 
	{
		Smarttv obj = new Smarttv();
		obj.on();
		obj.off();
		obj.volume();

	}

}
