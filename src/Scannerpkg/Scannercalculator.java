package Scannerpkg;

import java.util.Scanner;

public class Scannercalculator 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        char res;

        do
        {
            System.out.println("Enter value of a");
            int a = sc.nextInt();

            System.out.println("Enter value of b");
            int b = sc.nextInt();

            System.out.println("Choose operation +, -, *, /");
            char c = sc.next().charAt(0);

            switch (c) 
            {
                case '+':
                    System.out.println("Addition = " + (a + b));
                    break;

                case '-':
                    System.out.println("Substraction = " + (a - b));
                    break;

                case '*':
                    System.out.println("Multiplication = " + (a * b));
                    break;

                case '/':
                    System.out.println("Division = " + (a / b));
                    break;

                default:
                    System.out.println("Invalid input");
            }

            System.out.println("Do you want to continue....Y/N");
            res = sc.next().charAt(0);

        } 
        while (res == 'Y' || res == 'y');
    }
}