
import java.util.Scanner;

class InvalidUsernameException extends Exception {
    InvalidUsernameException(String message) {
        super(message);
    }
}

class InvalidPasswordException extends Exception {
    InvalidPasswordException(String message) {
        super(message);
    }
}

class Login {

    String username = "admin";
    String password = "12345";

    void validateUsername(String enteredUsername)
            throws InvalidUsernameException {

        if (!username.equals(enteredUsername)) {
            throw new InvalidUsernameException(
                "Invalid Username!"
            );
        }
    }

    void validatePassword(String enteredPassword)
            throws InvalidPasswordException {

        if (!password.equals(enteredPassword)) {
            throw new InvalidPasswordException(
                "Invalid Password!"
            );
        }
    }
}

public class LoginDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Login login = new Login();

        System.out.print("Enter Username: ");
        String enteredUsername = sc.nextLine();

        try {
            login.validateUsername(enteredUsername);

        } catch (InvalidUsernameException e) {
            System.out.println(e.getMessage());
            System.out.println("Login Terminated!");

            sc.close();
            return;
        }

        int attempts = 3;
        boolean isLoggedIn = false;

        while (attempts > 0) {

            System.out.print("Enter Password: ");
            String enteredPassword = sc.nextLine();

            try {
                login.validatePassword(enteredPassword);

                System.out.println("Login Successful!");

                isLoggedIn = true;
                break;

            } catch (InvalidPasswordException e) {

                attempts--;

                System.out.println(e.getMessage());

                if (attempts > 0) {
                    System.out.println(
                        "Remaining Attempts: " + attempts
                    );
                }
            }
        }

        if (!isLoggedIn) {
            System.out.println("Account Locked!");
        }

        sc.close();
    }
}
