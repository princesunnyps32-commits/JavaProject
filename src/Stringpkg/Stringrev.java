package Stringpkg;

public class Stringrev 
{

	public static void main(String[] args) 
	{
		String str1 = "Java";
		int n = str1.length() - 1;
		char last = str1.charAt(n);
		String rev = "";

//		System.out.println("Last letter = " + last);

		for (int i = n; i >= 0; i--) 
		{
			rev = rev + str1.charAt(i);
//			System.out.print(str1.charAt(i));
		}
		System.out.println(rev);

		if (str1.equals(rev)) 
		{
			System.out.println("Value is palindrome");
		} 
		else 
		{
			System.out.println("Value is not palindrome");
		}

	}

}
