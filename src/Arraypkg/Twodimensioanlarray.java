package Arraypkg;

import java.util.Scanner;

public class Twodimensioanlarray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int [][] ar = new int [3][2];
		
		System.out.println("Enter the values");
		for (int i=0; i<3; i++)
		{
			for (int j=0; j<2; j++)
			{
				ar[i][j]=sc.nextInt();
			}
		}
		System.out.println("Values are");
		for (int i=0; i<3; i++)
		{
			for (int j=0; j<2; j++)
			{
				System.out.print(ar[i][j]+ " ");;
			}
			System.out.println(" ");
		}


	}

}
