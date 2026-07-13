package javapackage;

public class Addition {

	// datatype variable name;
	int a, b;

	// Method access_modifier return_type methos_name (params/args){}
	public void add() {
		int sum;
		sum = a + b;
		System.out.println("Sum is " + sum);
	}

	public static void main(String[] args) {
		// Class name object reference name= new class(); - object creation syntax
		Addition obj = new Addition();
		obj.a = 10;
		obj.b = 15;
		System.out.println("Value of A " + obj.a);
		System.out.println("Value of B " + obj.b);

		obj.add(); // Used for calling the method. Method is add()

	}

}
