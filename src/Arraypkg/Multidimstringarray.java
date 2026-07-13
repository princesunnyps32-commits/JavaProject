package Arraypkg;

import java.util.Scanner;

public class Multidimstringarray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[][] ar = new String[3][2];

        System.out.println("Enter names");

        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 2; j++) 
            {
                ar[i][j] = sc.next();
            }
        }

        System.out.println("Names are");

        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 2; j++) 
            {
                System.out.print(ar[i][j] + " ");
            }

            System.out.println(); // Move here
        }
    }
}