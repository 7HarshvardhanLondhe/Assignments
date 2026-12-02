
package p3;

import p1.Employee;
import p2.HR;
import p2.SalesManager;
import p2.Admin;

public class Test {

    public static void main(String[] args) {

        Employee[] employees = new Employee[3];

        employees[0] = new HR(101, "Rahul", 30000, 5000);

        employees[1] = new SalesManager(
            102, "Amit", 40000, 8000, 100
        );

        employees[2] = new Admin(103, "Priya", 35000, 4000);

        for (int i = 0; i < employees.length; i++) {

            System.out.println("\nEmployee Details:");

            System.out.println(employees[i].toString());

            System.out.println(
                "Total Salary: " + employees[i].calSal()
            );
        }
    }
}
