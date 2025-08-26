import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password;
        boolean isValid = false;

        System.out.println("=== PASSWORD VALIDATOR ===");
        System.out.println("Password Requirements:");
        System.out.println("- At least 8 characters long");
        System.out.println("- At least one uppercase letter");
        System.out.println("- At least one lowercase letter");
        System.out.println("- At least one digit (0-9)");
        System.out.println();

        // TODO: Implement do-while loop here

        scanner.close();
    }

    // TODO: Create method to check if password has minimum length
    public static boolean hasMinimumLength(String password) {
        // Your code here
        if (password )

    }

    // TODO: Create method to check if password has uppercase letter
    public static boolean hasUppercase(String password) {
        // Your code here
    }

    // TODO: Create method to check if password has lowercase letter
    public static boolean hasLowercase(String password) {
        // Your code here
    }

    // TODO: Create method to check if password has at least one digit
    public static boolean hasDigit(String password) {
        // Your code here
    }
}