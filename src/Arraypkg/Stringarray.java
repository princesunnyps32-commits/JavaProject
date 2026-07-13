package Arraypkg;

import java.util.Scanner;

public class Stringarray
{
    public static void main(String[] args)
    {
        String[] names = new String[5];

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the names");

        
        for (int i = 0; i < 5; i++)
        {
            names[i] = sc.next();
        }

        System.out.println("Names are");

       
        for (int i = 0; i < 5; i++)
        {
            System.out.println(names[i]);
        }
    }
}