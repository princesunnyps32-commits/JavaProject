package Tasks;

import java.util.Scanner;

public class Scannervowelscount 
{

	public static void main(String[] args) 
	{

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a word:");
		String word = sc.next();

		int count = 0;

		for (int i = 0; i < word.length(); i++) 
		{

			char ch = word.charAt(i);

			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') 
			{
				count++;
			}
		}

		System.out.println("Vowels count = " + count);
	}
}