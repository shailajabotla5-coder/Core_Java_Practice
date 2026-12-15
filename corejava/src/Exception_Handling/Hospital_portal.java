package Exception_Handling;

import java.util.Scanner;

class InvalidPatientIdException extends Exception {
    InvalidPatientIdException(String msg) {
        super(msg);
    }
}

class InvalidReasonException extends Exception {
    InvalidReasonException(String msg) {
        super(msg);
    }
}

class InvalidAmountException extends Exception {
    InvalidAmountException(String msg) {
        super(msg);
    }
}

public class Hospital_portal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to our Hospital");

        try {

            System.out.println("Enter patient ID:");
            int id = sc.nextInt();

            if (id <= 0) {
                throw new InvalidPatientIdException("Invalid Patient ID");
            }

            sc.nextLine();

            System.out.println("Enter patient reason:");
            String reason = sc.nextLine();

            if (reason.trim().isEmpty()) {
                throw new InvalidReasonException("Invalid Patient Reason");
            }

            System.out.println("Enter patient sickness:");
            String sickness = sc.nextLine();

            System.out.println("Enter amount to pay:");
            double pay = sc.nextDouble();

            if (pay <= 0) {
                throw new InvalidAmountException("Invalid Amount");
            }

            System.out.println("\n------ Patient Details ------");
            System.out.println("Patient ID: " + id);
            System.out.println("Patient Reason: " + reason);
            System.out.println("Patient Sickness: " + sickness);
            System.out.println("Amount to Pay: " + pay);

        }

        catch (InvalidPatientIdException e) {
            System.out.println(e.getMessage());
        }

        catch (InvalidReasonException e) {
            System.out.println(e.getMessage());
        }

        catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }

        finally {
            System.out.println("Thank you for visiting our Hospital");
            
        }
    }
}