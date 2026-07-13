package Iterativestatementqns;

public class Armstrongnum 
{

	public static void main(String[] args) 
	{

		int i = 153;
		int n = 0;
		int original = i;
		int sum = 0;

		while (i > 0) 
		{
			n = i % 10; // Get last digit
			sum = sum + (n * n * n);
			i = i / 10; // Remove last digit
		}

		if (sum == original) 
		{
			System.out.println(original);
		}
	}
}
