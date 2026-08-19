package employee;
import java.util.Scanner;

class Employee {
    String name, designation;
    int age;
    double salary = 30000;
}

public class EmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Employee e = new Employee();

        int choice;

        do {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Create");
            System.out.println("2. Display");
            System.out.println("3. Raise Salary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                while (true) {

                    System.out.print("Enter your name: ");
                    e.name = sc.nextLine();

                    System.out.print("Enter your age: ");
                    e.age = sc.nextInt();

                    System.out.println("1. Programmer");
                    System.out.println("2. Manager");
                    System.out.println("3. Tester");
                    System.out.print("Select designation: ");
                    int d = sc.nextInt();
                    sc.nextLine();

                    if (d == 1)
                        e.designation = "Programmer";
                    else if (d == 2)
                        e.designation = "Manager";
                    else
                        e.designation = "Tester";

                    System.out.println("\nName: " + e.name);
                    System.out.println("Age: " + e.age);
                    System.out.println("Designation: " + e.designation);

                    System.out.print("Do you want to edit? (yes/no): ");
                    String ans = sc.nextLine();

                    if (ans.equalsIgnoreCase("no"))
                        break;
                }
            }

            else if (choice == 2) {

                System.out.println("\nName: " + e.name);
                System.out.println("Age: " + e.age);
                System.out.println("Designation: " + e.designation);
                System.out.println("Salary: " + e.salary);
            }

            else if (choice == 3) {

                System.out.print("Enter salary raise: ");
                double raise = sc.nextDouble();

                e.salary = e.salary + raise;

                System.out.println("Salary updated!");
                System.out.println("New Salary: " + e.salary);
            }

            else if (choice == 4) {
                System.out.println("Thank you!");
            }

        } while (choice != 4);

        sc.close();
    }
}