package Tasks;

import java.util.Scanner;

public class Vowelscount 
{
	public void vowelsnum() 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word");
		String name = sc.next();
		int count = 0;
		for (int i = 0; i < name.length(); i++) 
		{
			char ch = name.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') 
			{
				count++;
			}
		}
		System.out.println("Vowels count = " + count);
	}

	public static void main(String[] args) 
	{
		Vowelscount obj = new Vowelscount();
		obj.vowelsnum();
	}
}