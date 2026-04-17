import java.util.Scanner;

public class PasswordValidator {

    // Method to check password validity
    public static boolean validatePassword(String password) {
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean isValid = true;

        // Rule 1: Length check
        if (password.length() < 8) {
            System.out.println("❌ Password is too short (minimum 8 characters required)");
            isValid = false;
        }

        // Rule 2 & 3: Loop through characters
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }

            if (Character.isDigit(ch)) {
                hasDigit = true;
            }
        }

        // Feedback messages
        if (!hasUpper) {
            System.out.println("❌ Missing an uppercase letter");
            isValid = false;
        }

        if (!hasDigit) {
            System.out.println("❌ Missing a digit");
            isValid = false;
        }

        return isValid;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password;

        System.out.println("=== SafeLog Password Validator ===");

        // Retry mechanism using while loop
        while (true) {
            System.out.print("\nEnter your password: ");
            password = scanner.nextLine();

            if (validatePassword(password)) {
                System.out.println("✅ Password is valid and secure!");
                break;
            } else {
                System.out.println("🔁 Please try again.");
            }
        }

        scanner.close();
    }
}