package Arraypkg;

import java.util.Scanner;

public class Forisprgrm 
{

	public static void main(String[] args) 
	{

		Scanner sc = new Scanner(System.in);
		int[] a = new int[4];
		System.out.println("Enter number");
		for (int i = 0; i < 4; i++)
		{
			a[i] = sc.nextInt();

		}
		System.out.println("Numbers are");
		for (int v : a) 
		{
			System.out.println(v);
		}

	}

}
