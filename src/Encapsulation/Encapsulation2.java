package Encapsulation;

public class Encapsulation2 {

	public static void main(String[] args) {
		Encapsulationpgm obj = new Encapsulationpgm();
		System.out.println("The value of a " + obj.getA());
		obj.setA(10);
		System.out.println("Updated value of a " + obj.getA());
	}

}
