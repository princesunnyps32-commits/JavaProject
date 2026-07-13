package Stringpkg;

public class Stringmethods 
{

	public static void main(String[] args) 
	{

		String s1 = "Hello";
		String s2 = "World";

		// Concat

		System.out.println((s1.concat(s2)));
		System.out.println(1 + 2 + s1 + 5 + 4 + s2); // Before string it will be addition, after string all will be
														// considered like string

		// Contains

		String s3 = "Good Morning";
		System.out.println(s3.contains("Good"));

		// Equals

		String s4 = "Hello";
		String s5 = "hello";

		System.out.println(s4.equals(s5)); // output : false as case sensitive

		// EqualsIgnoreCase

		System.out.println(s4.equalsIgnoreCase(s5)); // output : true as not case sensitive

		// toUpperCase

		System.out.println(s4.toUpperCase());

		// toLowerCase

		System.out.println(s4.toLowerCase());

		// Trim

		String s6 = "  Hello  ";
		System.out.println(s6);
		System.out.println(s6.trim());
		
		//startswith
		
		System.out.println(s3.startsWith("Go"));

		//endswith
		
		System.out.println(s3.endsWith("ing"));
		
		//length
		
		System.out.println(s3.length());
		
		//charAt
		
		System.out.println(s3.charAt(3));
		
		//subString
		
		System.out.println(s3.substring(2,7));
		
		//split
		
		String s7 = "Hi Good Morning How are you";
		String [] ar = s7.split(" "); 	//split between whitespace in the sentence
		for(String v:ar)
		{
			System.out.println(v);
		}
		
		//toCharArray
		
		String s8 = "Java";
		char[] cs = s8.toCharArray();
		for(char v:cs)
		{
			System.out.println(v);
		}
		
		//replace
		System.out.println(s7.replace("Morning", "Evening"));
	}

}
