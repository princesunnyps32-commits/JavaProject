package Tasks;

import java.util.Scanner;

public class Printoddfromonetoten 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Print odd numbers");

		for (int i = 1; i <= 10; i++) 
		{
			if (i % 2 != 0) 
			{
				System.out.println(i);
			}
		}

	}

}
