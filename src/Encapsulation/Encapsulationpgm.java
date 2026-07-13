package Encapsulation;

public class Encapsulationpgm 
{
	private int a=5;
	private int b=10;

	public int getA() 	//to retrieve the value of a
	{
		return a;
	}

	public void setA(int a) 	//to update the value of a
	{
		this.a = a;
	}

	public static void main(String[] args) 
	{
		Encapsulationpgm obj = new Encapsulationpgm();
		System.out.println(obj.a);
		System.out.println(obj.b);
	}

}
