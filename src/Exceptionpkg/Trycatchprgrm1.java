package Exceptionpkg;

public class Trycatchprgrm1 
{

	public static void main(String[] args) 
	{
		try
		{
			int a =10, b=0;
			double c = a/b;
			System.out.println("Result " + c); 	//Runtime exception - arithematic exception
		}
		catch (Exception e) 	//catch(superclass classrefname)
		{
			System.out.println(e.getMessage());
		}
		System.out.println("Hello");

	}

}
