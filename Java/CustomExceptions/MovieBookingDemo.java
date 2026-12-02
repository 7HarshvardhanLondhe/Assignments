
import java.util.Scanner;

class InvalidTicketNumberException extends Exception {
    InvalidTicketNumberException(String message) {
        super(message);
    }
}

class TicketsSoldOutException extends Exception {
    TicketsSoldOutException(String message) {
        super(message);
    }
}

class MovieBooking {

    static int ticketPrice = 200;
    static int remainingTickets = 50;

    void bookTickets(int numberOfTickets)
            throws InvalidTicketNumberException,
                   TicketsSoldOutException {

        if (numberOfTickets <= 0) {
            throw new InvalidTicketNumberException(
                "Ticket number must be greater than zero."
            );
        }

        if (remainingTickets == 0 ||
            numberOfTickets > remainingTickets) {

            throw new TicketsSoldOutException(
                "Requested tickets are not available."
            );
        }

        // Deduct tickets only after successful validation
        remainingTickets = remainingTickets - numberOfTickets;

        int totalAmount = numberOfTickets * ticketPrice;

        System.out.println("\nBooking Successful for \"3 Idiots\"!");
        System.out.println("Tickets booked: " + numberOfTickets);
        System.out.println("Total amount: Rs. " + totalAmount);
    }
}

public class MovieBookingDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MovieBooking booking = new MovieBooking();

        while (true) {

            System.out.println("\nRemaining Tickets: " +
                               MovieBooking.remainingTickets);

            System.out.print("Enter number of tickets: ");
            int tickets = sc.nextInt();

            try {
                booking.bookTickets(tickets);

            } catch (InvalidTicketNumberException e) {
                System.out.println(e.getMessage());

            } catch (TicketsSoldOutException e) {
                if (MovieBooking.remainingTickets == 0) {
                    System.out.println("Sorry! Tickets are sold out.");
                    break;
                } else {
                    System.out.println(e.getMessage());
                }
            }
        }

        sc.close();
    }
}
