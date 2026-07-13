package Inheritanceprgrm;

class Animal 
{
	public void animalmethod() 
	{
		System.out.println("Animal Method");
	}
}

class Dog extends Animal 
{
	public void dogmethod() 
	{
		System.out.println("Dog Method");
	}
}

class Babydog extends Dog 
{
	public void babydogmethod() 
	{
		System.out.println("Baby Dog Method");
	}
}

public class Multilevelinheritence 
{

	public static void main(String[] args) 
	{
		Babydog obj = new Babydog();
		obj.animalmethod();
		obj.dogmethod();
		obj.babydogmethod();

	}

}
