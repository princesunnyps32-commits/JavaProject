package Inheritanceprgrm;

class Animals
{
	int a=20;
	public void animalmethod()
	{
		System.out.println("Animal Method");
	}
}

class Lion extends Animals
{
	public void lionmethod()
	{
		System.out.println("Lion Method");
	}
}

class Tiger extends Animals
{
	public void tigermethod()
	{
		System.out.println("Tiger Method");
	}
}

public class Heirarchyinheritance 
{

	public static void main(String[] args) 
	{
		Lion obj = new Lion();
		obj.a=10;
		System.out.println(obj.a);
		obj.animalmethod();
		obj.lionmethod();
		
		Tiger obj1 = new Tiger();
		obj1.animalmethod();
		obj1.tigermethod();

	}

}
