package Accessmodifierspkg1;

public class Sample {
	

	public static void main(String[] args) 
	{
		Modifiers obj = new Modifiers();
//		System.out.println("Private variable " + obj.a); 	//Private variable cannot be accessed outside the package
		System.out.println("Default variable " + obj.b);
		System.out.println("Protected variable " + obj.c);
		System.out.println("Public variable " + obj.d);
	}

}
