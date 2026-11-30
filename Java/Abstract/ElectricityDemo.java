


import java.util.Scanner;

abstract class ElectricityBill {
    String customerName;
    int units;

    ElectricityBill(String customerName, int units) {
        this.customerName = customerName;
        this.units = units;
    }

    void showUsage() {
        System.out.println("\nCustomer Name: " + customerName);
        System.out.println("Units Consumed: " + units);
    }

    abstract double calculateBill();

    final void generateBill() {
        showUsage();

        double bill = calculateBill();

        double tax = bill * 0.05;
        double fixedCharge = 50;

        double finalBill = bill + tax + fixedCharge;

        System.out.println("Unit Charges: Rs. " + bill);
        System.out.println("Tax (5%): Rs. " + tax);
        System.out.println("Fixed Charge: Rs. " + fixedCharge);
        System.out.println("Final Bill: Rs. " + finalBill);
    }
}

class ResidentialBill extends ElectricityBill {

    ResidentialBill(String name, int units) {
        super(name, units);
    }

    double calculateBill() {
        double bill;

        if (units <= 100) {
            bill = units * 2.5;
        } else if (units <= 300) {
            bill = (100 * 2.5) + ((units - 100) * 3.5);
        } else {
            bill = (100 * 2.5) +
                   (200 * 3.5) +
                   ((units - 300) * 5);
        }

        if (units > 500) {
            bill = bill + 150;
        }

        return bill;
    }
}

class CommercialBill extends ElectricityBill {

    CommercialBill(String name, int units) {
        super(name, units);
    }

    double calculateBill() {
        double bill = units * 6.5;

        if (units < 200 && bill < 1500) {
            bill = 1500;
        }

        if (units > 1000) {
            bill = bill + (bill * 0.08);
        }

        return bill;
    }
}

public class ElectricityDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Residential");
        System.out.println("2. Commercial");

        System.out.print("Select Customer Type: ");
        int choice = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        ElectricityBill bill;

        if (choice == 1) {
            bill = new ResidentialBill(name, units);
        } else if (choice == 2) {
            bill = new CommercialBill(name, units);
        } else {
            System.out.println("Invalid Customer Type!");
            sc.close();
            return;
        }

        bill.generateBill();

        sc.close();
    }
}
