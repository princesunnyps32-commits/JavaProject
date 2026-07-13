package Stringpkg;

public class Wordrev {

	public static void main(String[] args) 
	{
        String s = "Java program is simple";
		
		String [] w = s.split(" ");
		
//		for (String temp:w)
//		{
//			System.out.println(temp);
//		}
		int n=w.length-1;
		
		for (int i=n; i>=0; i--)
		{
			System.out.print(w[i] + " ");
		}
		

	}

}
