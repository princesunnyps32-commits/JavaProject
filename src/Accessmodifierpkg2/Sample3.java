package Accessmodifierpkg2;

import Accessmodifierspkg1.Modifiers;

public class Sample3 extends Modifiers
{
    public static void main(String[] args)
    {
    	Sample3 obj = new Sample3(); 	//Here obj is child class object
//		System.out.println("Private variable " + obj.a);		
//		System.out.println("Default variable " + obj.b);

		System.out.println("Protected variable " + obj.c);
		
		System.out.println("Public variable " + obj.d);
    }
}