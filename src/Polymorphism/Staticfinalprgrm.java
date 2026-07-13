package Polymorphism;

public class Staticfinalprgrm 
{
	static String company = "Luminar";
	final double pie = 3.14;
	static final double pievalue = 3.14;

	public static void main(String[] args)

	{
		// Static
		System.out.println(company); // Before changing

		company = "Luminar kochi";
		System.out.println(company); // After changing

		// Final
		Staticfinalprgrm obj = new Staticfinalprgrm();
		System.out.println(obj.pie);

		// StaticFinal
		System.out.println(obj.pievalue);

	}

}
