package EmployeePromotionSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee e1 = new Employee(111, "Sumukha", "Developer", 25000, Promotions.JUNIOR);
        Employee e2 = new Employee(222, "Sachin", "Tester", 20000, Promotions.MID);
        Employee e3 = new Employee(333, "Sumanth", "Tester", 40000, Promotions.SENIOR);
        Employee e4 = new Employee(444, "Suhaas", "Developer", 22000, Promotions.LEAD);
        Employee e5 = new Employee(555, "Yash", "HR", 25000, Promotions.MID);
        Employee[] employees = new Employee[5];

        employees[0] = e1;
        employees[1] = e2;
        employees[2] = e3;
        employees[3] = e4;
        employees[4] = e5;

        System.out.println("--- All Employees ---");
        for (int i = 0; i < 5; i++) {
            employees[i].display();
        }

        while (true) {
            System.out.println("Which employee you want to promote?");
            int choice = sc.nextInt();
            if (choice > 5) {
                System.out.println("Invalid employee choosen");
                return;
            }

            if (choice <= 5 && choice > 0) {
                employees[choice].promote();
                employees[choice].display();
            }

            System.out.println("You still want to any one?");
            System.out.println("1. For yes\n2. to exit");
            choice = sc.nextInt();

            if (choice == 2)
                return;

        }

    }
}
