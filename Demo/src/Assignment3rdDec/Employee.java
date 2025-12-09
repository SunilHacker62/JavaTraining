package Assignment3rdDec;

public class Employee {
	String name;
	int age;
	double salary;
	
	Employee(String name, int age, double salary) {
		this.name = name;
		this.age = age;
		this.salary = salary;
	}
	
	void display () {
		
		System.out.println("_________________________");
		System.out.println("Name :"+name);
		System.out.println("Age :" +age);
		System.out.println("Salary :"+salary);
	}
	
	void raiseSalary(double percent) {
		salary += (salary*percent/100);
	}

}
