package Exception_Handling;

import java.util.Scanner;

class InvalidLicenseNumberException extends Exception {
    InvalidLicenseNumberException(String msg) {
        super(msg);
    }
}

class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

class InvalidDrivetestQualifiedException extends Exception {
    InvalidDrivetestQualifiedException(String msg) {
        super(msg);
    }
}

class InvalidAmountException extends Exception {
    InvalidAmountException(String msg) {
        super(msg);
    }
}

   public class vehicle_Registration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("*******Enter the customer information********");
            System.out.println("Enter customer age:");
            String age = sc.nextLine();

            if (age.isEmpty())
                throw new InvalidAgeException("Age is required");

            int customerAge = Integer.parseInt(age);

            if (customerAge < 18)
                throw new InvalidAgeException("Age must be 18 or above");

           
            System.out.println("Enter license number:");
            String licenseNumber = sc.nextLine();

            if (licenseNumber.isEmpty())
                throw new InvalidLicenseNumberException("License number is required");

            if (licenseNumber.length() < 8)
                throw new InvalidLicenseNumberException("Invalid license number");

          
            System.out.println("Are you qualified for driving test (true/false):");
            String testInput = sc.nextLine();

            if (testInput.isEmpty())
                throw new InvalidDrivetestQualifiedException("Driving test qualification is required");

            if (!testInput.equalsIgnoreCase("true") &&
                !testInput.equalsIgnoreCase("false"))
                throw new InvalidDrivetestQualifiedException("Enter true or false");

            boolean isDriveTestQualified = Boolean.parseBoolean(testInput);

            if (!isDriveTestQualified)
                throw new InvalidDrivetestQualifiedException("Driving test not qualified");

          
            System.out.println("Enter amount:");
            String amountInput = sc.nextLine();

            if (amountInput.isEmpty())
                throw new InvalidAmountException("Amount is required");

            double amount = Double.parseDouble(amountInput);

            if (amount <= 0)
                throw new InvalidAmountException("Amount must be greater than zero");

            System.out.println("\nVehicle Registration Successful!");
            System.out.println("Customer Age: " + customerAge);
            System.out.println("License Number: " + licenseNumber);
            System.out.println("Driving Test Qualified: " + isDriveTestQualified);
            System.out.println("Amount: " + amount);

        }
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidLicenseNumberException e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidDrivetestQualifiedException e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
        catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric data");
        }
        System.out.println(" *********Registration successfull***********");
        
    }
}