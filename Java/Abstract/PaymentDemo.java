


abstract class Payment {
    int paymentId;
    double amount;
    String payerName;
    String status = "PENDING";

    Payment(int paymentId, double amount, String payerName) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.payerName = payerName;
    }

    void printSummary() {
        System.out.println("\nPayment ID: " + paymentId);
        System.out.println("Payer Name: " + payerName);
        System.out.println("Amount: " + amount);
        System.out.println("Status: " + status);
    }

    final void process() {
        System.out.println("\nProcessing Payment...");

        if (validate()) {
            deductAmount();
            sendNotification();
            status = "SUCCESS";
            System.out.println("Payment Successful!");
        } else {
            status = "FAILED";
            System.out.println("Payment Failed!");
        }
    }

    abstract boolean validate();

    abstract void deductAmount();

    abstract void sendNotification();
}

class CardPayment extends Payment {
    String cardNumber;
    String cvv;

    CardPayment(int id, double amount, String name,
                String cardNumber, String cvv) {
        super(id, amount, name);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    boolean validate() {
        return cardNumber.length() == 16 &&
               cvv.length() == 3 &&
               amount > 0;
    }

    void deductAmount() {
        System.out.println("Amount deducted using Card.");
    }

    void sendNotification() {
        System.out.println("Card payment notification sent.");
    }
}

class UPIPayment extends Payment {
    String upiId;

    UPIPayment(int id, double amount, String name, String upiId) {
        super(id, amount, name);
        this.upiId = upiId;
    }

    boolean validate() {
        return upiId.contains("@") &&
               amount >= 1 && amount <= 100000;
    }

    void deductAmount() {
        System.out.println("Amount deducted using UPI.");
    }

    void sendNotification() {
        System.out.println("UPI payment notification sent.");
    }
}

public class PaymentDemo {
    public static void main(String[] args) {

        Payment p1 = new CardPayment(
            101, 5000, "Rahul",
            "1234567890123456", "123"
        );

        Payment p2 = new UPIPayment(
            102, 2500, "Amit", "amit@upi"
        );

        Payment p3 = new CardPayment(
            103, 1000, "Priya",
            "12345", "123"
        );

        Payment[] payments = {p1, p2, p3};

        for (Payment p : payments) {
            p.process();
            p.printSummary();
        }
    }
}
