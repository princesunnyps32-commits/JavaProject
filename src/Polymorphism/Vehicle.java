package Polymorphism;

class Vehicles
{
	public void drive()
	{
		System.out.println("Vehicle details");
	}
	
}

class Car extends Vehicles
{

	@Override
	public void drive() {
		System.out.println("Repairing car");
		super.drive();
	}
	
}

public class Vehicle {

	public static void main(String[] args) {
		Car obj = new Car();
		obj.drive();
				

	}

}
