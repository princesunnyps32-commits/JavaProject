package conditionalstatements;

public class Calculator {

	public static void main(String[] args) 
	{
		int a=20, b=10;
		char c = '+';
		switch (c) 
		{
		case '+':
			System.out.println(a + b);
			break;
		case '-':
			System.out.println(a - b);
			break;
		case '*':
			System.out.println(a * b);
			break;
		case '/':
			System.out.println(a / b);
			break;
		default:
			System.out.println("invalid");
		}

	}

}
