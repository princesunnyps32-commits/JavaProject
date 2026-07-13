package javapackage;

public class Variabletypes {

	//Instance variable
	int a=5;
	int b=2;
	
	//Static variable
	static String school="Abc";
	
	public void local() { //Method access_modifier return_type methos_name (params/args){}
		System.out.println("local method");
		
		int c=10; //local variable
		System.out.println(c);
	}
	
	public void display() { //method
		System.out.println("Display method");
		System.out.println(a);
		System.out.println(b);
		//System.out.println(c); //Shows error because c is local variable
		System.out.println(school);
	}
	
	public static void main(String[] args) {
		Variabletypes obj= new Variabletypes(); //object creation
		//obj.a8;
		System.out.println(obj.a);
		System.out.println(obj.b);
		//System.out.println(obj.c); //Shows error because c is local variable
		//school="asd";
		System.out.println(school); //Static variables can be accessed directly without creating an object
		
		obj.display();
		obj.local();
		

	}

}
