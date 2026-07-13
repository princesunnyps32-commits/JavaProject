package javapackage;

public class Operators {

	public static void main(String[] args) {
		int a=20, b=10;
		System.out.println("Arithematic operators");
		System.out.println("a+b= " + (a+b));
		System.out.println("a-b= " + (a-b));
		System.out.println("a*b= " + (a*b));
		System.out.println("a/b= " + (a/b));  // result will be quotient
		System.out.println("a%b= " + (a%b));  // result will be reminder

		System.out.println();
		System.out.println("Assignment operators"); //=, +=, -=, etc...
		int c=30;
		System.out.println("a+=b is " + (a+=b)); //a=a+b, a=20+10,   a has been updated as 30 
		System.out.println("a-=b is " + (a-=b)); //a=a-b, a=30-10,   a has been updated as 20
		
		System.out.println();
		
		System.out.println("Relational operators");
		System.out.println("a<b " + (a<b));
		System.out.println("a<=b " + (a<=b));
		System.out.println("a>b " + (a>b));
		System.out.println("a>=b " + (a>=b));
		System.out.println("a==b " + (a==b));
		System.out.println("a!=b " + (a!=b));
		
		System.out.println();
		
		System.out.println("Logical operators"); // &&, ||, !
		System.out.println("AND");
		String un ="abc@123";
		String pass ="1245";
		System.out.println(un == "abc@123" && pass== "1245"); // return true because values are same
		System.out.println(un == "abc" && pass== "123");  // return false because values are not same. (abc@123 == abc && 1245 ==123)
		
		System.out.println("OR");
		System.out.println(un == "abc" || pass== "1245");  // return true because one of the value is same. (pass==1245)
		
		System.out.println("NOT");
		System.out.println(!(un == "abc"));
		
	}

}
