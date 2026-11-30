
import java.util.Scanner;

abstract class InsurancePolicy {
    String policyHolderName;
    double basePremium;

    InsurancePolicy(String name, double basePremium) {
        this.policyHolderName = name;
        this.basePremium = basePremium;
    }

    abstract double calculatePremium();

    void printPolicyDetails() {
        System.out.println("\nPolicy Holder: " + policyHolderName);
        System.out.println("Base Premium: Rs. " + basePremium);
        System.out.println("Final Premium: Rs. " + calculatePremium());
    }
}

class CarInsurance extends InsurancePolicy {
    int carAgeInYears;
    boolean hadAccidentInLastYear;
    double carValue;

    CarInsurance(String name, double premium, int age,
                 boolean accident, double carValue) {
        super(name, premium);
        this.carAgeInYears = age;
        this.hadAccidentInLastYear = accident;
        this.carValue = carValue;
    }

    double calculatePremium() {
        double premium = basePremium;

        if (carAgeInYears <= 3) {
            premium = premium + (premium * 0.10);
        } else if (carAgeInYears <= 7) {
            premium = premium + (premium * 0.20);
        } else {
            premium = premium + (premium * 0.30);
        }

        if (hadAccidentInLastYear) {
            premium = premium + (premium * 0.25);
        } else {
            premium = premium - (premium * 0.10);
        }

        if (carValue > 1000000) {
            premium = premium + 2000;
        }

        return premium;
    }
}

class HealthInsurance extends InsurancePolicy {
    int age;
    boolean isSmoker;
    boolean hasPreExistingDisease;

    HealthInsurance(String name, double premium, int age,
                    boolean smoker, boolean disease) {
        super(name, premium);
        this.age = age;
        this.isSmoker = smoker;
        this.hasPreExistingDisease = disease;
    }

    double calculatePremium() {
        double premium = basePremium;

        if (age < 30) {
            premium = premium + (premium * 0.10);
        } else if (age <= 45) {
            premium = premium + (premium * 0.25);
        } else {
            premium = premium + (premium * 0.40);
        }

        if (isSmoker) {
            premium = premium + (premium * 0.30);
        } else {
            premium = premium - (premium * 0.05);
        }

        if (hasPreExistingDisease) {
            premium = premium + (premium * 0.20);
        }

        return premium;
    }
}

public class InsuranceDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Car Insurance");
        System.out.println("2. Health Insurance");

        System.out.print("Choose Policy Type: ");
        int choice = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Policy Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Base Premium: ");
        double basePremium = sc.nextDouble();

        InsurancePolicy policy;

        if (choice == 1) {

            System.out.print("Enter Car Age: ");
            int carAge = sc.nextInt();

            System.out.print("Had Accident Last Year? (true/false): ");
            boolean accident = sc.nextBoolean();

            System.out.print("Enter Car Value: ");
            double carValue = sc.nextDouble();

            policy = new CarInsurance(
                name, basePremium, carAge, accident, carValue
            );

        } else if (choice == 2) {

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            System.out.print("Are You Smoker? (true/false): ");
            boolean smoker = sc.nextBoolean();

            System.out.print("Have Pre-existing Disease? (true/false): ");
            boolean disease = sc.nextBoolean();

            policy = new HealthInsurance(
                name, basePremium, age, smoker, disease
            );

        } else {
            System.out.println("Invalid Policy Type!");
            sc.close();
            return;
        }

        policy.printPolicyDetails();

        sc.close();
    }
}
