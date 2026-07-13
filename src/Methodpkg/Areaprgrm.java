package Methodpkg;

public class Areaprgrm 
{
	int l = 5;
	int b = 2;
	
	public void  triangle() 
	{
		
		double a = 0.5*l*b;
		System.out.println(a);
		
	}
	
	public void circle (int r)
	{
		double areacircle = 3.14*r*r;
		System.out.println("Circle area = " + areacircle);
	}
	
	public int rectangle ()
	{
		int recarea = l*b;
		return recarea;
	}
	
	public int square (int a)
	{
		
		int areasquare = a*a;
		return areasquare ;
	}

	public static void main(String[] args) 
	{
		Areaprgrm obj = new Areaprgrm();
		obj.triangle();
		
		obj.circle(5);
		
		System.out.println(obj.rectangle());
		
		System.out.println(obj.square(5));
	}
	

}
