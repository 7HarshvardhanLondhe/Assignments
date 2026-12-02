
class EmptyNameException extends Exception {
    EmptyNameException(String message) {
        super(message);
    }
}

class UnderageException extends Exception {
    UnderageException(String message) {
        super(message);
    }
}

class InvalidPercentageException extends Exception {
    InvalidPercentageException(String message) {
        super(message);
    }
}

class NotFitForAdmissionException extends Exception {
    NotFitForAdmissionException(String message) {
        super(message);
    }
}

class FeesNotPaidException extends Exception {
    FeesNotPaidException(String message) {
        super(message);
    }
}

class InsufficientFeesException extends Exception {
    InsufficientFeesException(String message) {
        super(message);
    }
}

class AdmissionForm {
    String studentName;
    int age;
    double percentage;
    double courseFees;
    double feesPaid;

    AdmissionForm(String studentName, int age, double percentage,
                  double courseFees, double feesPaid) {
        this.studentName = studentName;
        this.age = age;
        this.percentage = percentage;
        this.courseFees = courseFees;
        this.feesPaid = feesPaid;
    }

    void validateForm() throws EmptyNameException,
            UnderageException, InvalidPercentageException,
            NotFitForAdmissionException, FeesNotPaidException,
            InsufficientFeesException {

        if (studentName == null || studentName.trim().isEmpty()) {
            throw new EmptyNameException("Student name cannot be empty.");
        }

        if (age < 17) {
            throw new UnderageException("Student must be at least 17 years old.");
        }

        if (percentage < 0 || percentage > 100) {
            throw new InvalidPercentageException("Percentage must be between 0 and 100.");
        }

        if (percentage < 35) {
            throw new NotFitForAdmissionException("Student is not eligible for admission.");
        }

        if (feesPaid <= 0) {
            throw new FeesNotPaidException("No course fees have been paid.");
        }

        if (feesPaid < courseFees * 0.30) {
            throw new InsufficientFeesException("At least 30% of course fees must be paid.");
        }
    }
}

public class AdmissionDemo {
    public static void main(String[] args) {

        AdmissionForm form1 = new AdmissionForm(
            "Rahul", 19, 75, 100000, 40000
        );

        AdmissionForm form2 = new AdmissionForm(
            "Amit", 16, 80, 100000, 40000
        );

        AdmissionForm form3 = new AdmissionForm(
            "Priya", 20, 30, 100000, 40000
        );

        AdmissionForm[] forms = {form1, form2, form3};

        for (AdmissionForm form : forms) {

            try {
                form.validateForm();
                System.out.println("Admission Successful!");

            } catch (EmptyNameException e) {
                System.out.println(e.getMessage());

            } catch (UnderageException e) {
                System.out.println(e.getMessage());

            } catch (InvalidPercentageException e) {
                System.out.println(e.getMessage());

            } catch (NotFitForAdmissionException e) {
                System.out.println(e.getMessage());

            } catch (FeesNotPaidException e) {
                System.out.println(e.getMessage());

            } catch (InsufficientFeesException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
