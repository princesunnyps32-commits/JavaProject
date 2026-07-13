package conditionalstatements;

public class Nestedifprogram {

	public static void main(String[] args) 
	{
		int age = 22, weight = 60;

		if (age >= 18) 
		{
			if (weight > 50) 
			{
				System.out.println("Eligible for blood donation");
			}
			else 
			{
				System.out.println("Not eligibe due to low weight");
			}
		}
		else 
		{
			System.out.println("Not eligible due to under age");
		}

	}

}
