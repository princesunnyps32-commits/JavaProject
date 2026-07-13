package Arraypkg;

import java.util.Scanner;

public class Signledimensionalarray 
{

	public static void main(String[] args) 
	{
		// Int [] ar = new int[4];
		int[] a = new int[3]; // array length is 3, index position will be upto 2, 3-1=2
		System.out.println("Enter the number");

		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < 3; i++) 
		{
			a[i] = sc.nextInt();
		}
		System.out.println("Array values are");

		for (int i = 0; i < 3; i++) {
			System.out.println(a[i]);
		}

	}

}
