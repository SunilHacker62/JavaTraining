package Assignment3rdDec;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeMain {
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> list = new ArrayList<>();

        while (true) {
            System.out.println("\n===== EMPLOYEE MENU =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Raise Salary");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Select Employee Type:");
                    System.out.println("1. Programmer");
                    System.out.println("2. Project Manager");
                    System.out.println("3. Tester");
                    int type = sc.nextInt();

                    Employee emp = null;

                    if (type == 1)
                        emp = new Programmer(name, age);
                    else if (type == 2)
                        emp = new ProjectManager(name, age);
                    else if (type == 3)
                        emp = new Tester(name, age);
                    else {
                        System.out.println("Invalid employee type!");
                        break;
                    }

                    list.add(emp);
                    System.out.println("Employee added successfully!");
                    break;

                case 2:
                    if (list.isEmpty()) {
                        System.out.println("No employees to display.");
                    } else {
                        System.out.println("\n--- Employee Details ---");
                        for (Employee e : list) {
                            e.display();
                        }
                    }
                    break;

                case 3:
                    if (list.isEmpty()) {
                        System.out.println("No employees available.");
                        break;
                    }

                    System.out.println("Enter employee index (starting from 1): ");
                    for (int i = 0; i < list.size(); i++) {
                        System.out.println((i + 1) + ". " + list.get(i).name);
                    }

                    int index = sc.nextInt();
                    if (index < 1 || index > list.size()) {
                        System.out.println("Invalid employee index!");
                        break;
                    }

                    Employee selected = list.get(index - 1);

                    System.out.print("Enter raise percentage: ");
                    double percent = sc.nextDouble();

                    selected.raiseSalary(percent);
                    System.out.println("Salary updated successfully!");
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

}
