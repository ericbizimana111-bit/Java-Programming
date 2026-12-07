
import regex_project_registration.*;


import java.util.Scanner;
import java.util.regex.Pattern;

public class RegistrationSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Regular expression patterns
        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        String phoneRegex = "^[0-9]{10}$";
        String passwordRegex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).{8,}$";
        String usernameRegex = "^[A-Za-z0-9_]{4,15}$";


        // Collect user information
        System.out.println("=== USER REGISTRATION ===");
        System.out.print("Enter email: ");
        String email = input.nextLine();
        System.out.print("Enter phone number: ");
        String phone = input.nextLine();
        System.out.print("Enter password: ");
        String password = input.nextLine();
        System.out.print("Enter username: ");
        String username = input.nextLine();


        // Validate information
        boolean validEmail = Pattern.matches(emailRegex, email);
        boolean validPhone =  Pattern.matches(phoneRegex, phone);
        boolean validPassword = Pattern.matches(passwordRegex, password);
        boolean validUsername =  Pattern.matches(usernameRegex, username);

        // Display validation results
        System.out.println("\n=== VALIDATION RESULTS ===");
        System.out.println("Email: " + (validEmail ? "Valid" : "Invalid"));
        System.out.println("Phone: " + (validPhone ? "Valid" : "Invalid"));
        System.out.println("Password: " + (validPassword ? "Valid" : "Invalid"));
        System.out.println("Username: " + (validUsername ? "Valid" : "Invalid"));


        // Accept or reject registration
        if (validEmail && validPhone && validPassword && validUsername) {
            System.out.println("\nRegistration successful!");
        } else {
            System.out.println("\nRegistration failed. Please correct your information.");
        }
        input.close();
    }
}
