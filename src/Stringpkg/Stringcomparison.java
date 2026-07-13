package Stringpkg;

public class Stringcomparison 
{

	public static void main(String[] args) 
	{
		String str1 = "Hello";
		String str2 = "Hello"; // Declaration using string literal

		String str3 = new String("Hello");
		String str4 = new String("Hello"); // Declaration using new keyword

//		if (str1 == str3) //Comparison happens between the reference ids, not the actual value.
//		{
//			System.out.println("The strings are equal");
//		} else
//
//		{
//			System.out.println("Strings are not equal");
//		}
		if (str1.equals(str3)) //Comparison happens between actual value.
		{
			System.out.println("The strings are equal");
		} else

		{
			System.out.println("Strings are not equal");
		}


	}

}
