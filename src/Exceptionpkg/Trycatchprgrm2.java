package Exceptionpkg;

public class Trycatchprgrm2 
{

	public static void main(String[] args) 
	{
		try 
		{
			String s = null;
			System.out.println(s.length());

		} 
		
		catch (NullPointerException e) 
		{
			System.out.println(e.getMessage());
		}

		finally 
		{
			System.out.println("Finally session");
		}

	}

}
