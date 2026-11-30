
class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void calSalary() {
        System.out.println("Employee Salary: " + salary);
    }
}

class Admin extends Employee {
    double allowance;

    Admin(int id, String name, double salary, double allowance) {
        super(id, name, salary);
        this.allowance = allowance;
    }

    void calSalary() {
        System.out.println("Admin Salary: " + (salary + allowance));
    }
}

class SalesManager extends Employee {
    double incentive;
    int target;

    SalesManager(int id, String name, double salary,
                 double incentive, int target) {
        super(id, name, salary);
        this.incentive = incentive;
        this.target = target;
    }

    void calSalary() {
        System.out.println("Sales Manager Salary: " + (salary + incentive));
    }
}

class HR extends Employee {
    double commission;

    HR(int id, String name, double salary, double commission) {
        super(id, name, salary);
        this.commission = commission;
    }

    void calSalary() {
        System.out.println("HR Salary: " + (salary + commission));
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {

        Employee e;

        e = new Admin(101, "Rahul", 30000, 5000);
        e.calSalary();

        e = new SalesManager(102, "Amit", 40000, 8000, 100);
        e.calSalary();

        e = new HR(103, "Priya", 35000, 3000);
        e.calSalary();
    }
}