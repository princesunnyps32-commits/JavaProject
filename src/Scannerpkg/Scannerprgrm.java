package Scannerpkg;

import java.util.Scanner;

public class Scannerprgrm 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Student details");
		
		System.out.println("Enter the roll number");
		int rollnumber = sc.nextInt();
		
		System.out.println("Enter the name");
		String name = sc.next();
		
		sc.nextLine();	//for avoiding error between next and nextline
		
		System.out.println("Enter the address");
		String address = sc.nextLine();
		
		System.out.println("Grade");
		char grade = sc.next().charAt(0);
		
		System.out.println("Enter the height");
		Double height = sc.nextDouble();
		
		System.out.println("Details");
		System.out.println("Roll number = " + rollnumber);
		System.out.println("Name = " + name);
		System.out.println("Address = " + address);
		System.out.println("Grade = " + grade);
		System.out.println("Height = " + height);

	}

}
