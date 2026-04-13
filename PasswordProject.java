import java.util.Scanner;

// Step 1: Create UserAccount Class
class UserAccount {
    private String username;
    private String password;

    public UserAccount(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}

// Step 2 & 3: Create SecurityValidator Class with isValid logic
class SecurityValidator {

    public boolean isValid(UserAccount user) {
        String password = user.getPassword();
        
        boolean hasLength = password.length() >= 8;
        boolean hasDigit = false;
        boolean hasUpper = false;

        // Step 5 & 6: Check for Numeric and Uppercase characters
        for (char ch : password.toCharArray()) {
            if (Character.isDigit(ch)) hasDigit = true;
            if (Character.isUpperCase(ch)) hasUpper = true;
        }

        // Print detailed validation progress
        System.out.println("\n--- Validation Result ---");
        System.out.println("Checking requirements...");
        System.out.println("[" + (hasLength ? "✔" : "X") + "] Minimum 8 characters");
        System.out.println("[" + (hasDigit ? "✔" : "X") + "] Contains numeric digit");
        System.out.println("[" + (hasUpper ? "✔" : "X") + "] Contains uppercase letter");

        // Step 7 & 8: Combine conditions and return
        return hasLength && hasDigit && hasUpper;
    }
}

// Step 9: Test in Main Method
public class PasswordProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String userNm = sc.nextLine();
        
        System.out.print("Enter Password: ");
        String passWd = sc.nextLine();

        // Create objects
        UserAccount account = new UserAccount(userNm, passWd);
        SecurityValidator validator = new SecurityValidator();

        // Perform validation
        if (validator.isValid(account)) {
            System.out.println("\nRESULT: Password is VALID");
        } else {
            System.out.println("\nRESULT: Password is INVALID");
        }
        
        sc.close();
    }
}