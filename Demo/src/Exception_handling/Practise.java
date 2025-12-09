package Exception_handling;

import java.util.Scanner;

public class Practise {
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Name");
			String name = sc.next();
			System.out.println("Enter Age");
			int age = sc.nextInt();
			System.out.println(name);
			System.out.println(age);
		}
		catch (Exception e) {
			System.out.println("Invalid input please enter the valid input"+" "+e);
		}
	}

}
