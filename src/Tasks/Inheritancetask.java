package Tasks;

class Member 
{
	String name;
	int age;
	int salary;

	public void printdetails() 
	{
		System.out.println("Name is " + name);
		System.out.println("Age is " + age);
		System.out.println("Salary is " + salary);
	}
}

class Employee extends Member 
{
	String specification;

	public void employeedetails() 
	{
		System.out.println("Specifications are " + specification);
	}
}

class Manager extends Member 
{
	String department;

	public void managerdetails() 
	{
		System.out.println("Department is " + department);
	}
}

public class Inheritancetask 
{	public static void main(String[] args) 
	{
		Employee obj = new Employee();
		obj.name = "Prince";
		obj.age = 26;
		obj.salary = 10000;
		obj.specification = "Specification";
		obj.printdetails();
		obj.employeedetails();
		
		Manager obj1 = new Manager();
		obj1.name = "Prince";
		obj1.age = 26;
		obj1.salary = 10000;
		obj1.department = "HR";
		obj1.printdetails();
		obj1.managerdetails();
	}

}
