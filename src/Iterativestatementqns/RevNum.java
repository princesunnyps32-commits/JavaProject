package Iterativestatementqns;

public class RevNum 
{

	public static void main(String[] args) 
	{

		int i = 123;
		int original = i;

		int rem = 0;
		int rev = 0;

		while (i > 0) 
		{

			rem = i % 10;
			rev = (rev * 10) + rem;
			i = i / 10;
		}

		System.out.println(rev);

		if (original == rev) 
		{
			System.out.println("Number is palindrome");
		} else 
		{
			System.out.println("Number is not palindrome");
		}
	}
}