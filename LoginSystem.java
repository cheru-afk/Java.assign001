import java.io.Console;
import java.util.Scanner;
//login sytem to enter and validate username and password
public class LoginSystem {
    private static final String USERNAME = "Cheru";
    private static final String PASSWORD = "*****";
    private static final int MAX_ATTEMPTS = 3;

    public static void main(String[] args) {
        new LoginSystem().performLogin();
    }
//To perform and output the login text
    public void performLogin() {
        try (Scanner scanner = new Scanner(System.in)) {
            Console console = System.console();
            int attempts = 0;
            
            System.out.println("=================================");
            System.out.println("   WELCOME TO LOGIN SYSTEM");
            System.out.println("=================================\n");
            
            while (attempts < MAX_ATTEMPTS) { // User to enter the userrname and give 3 tries
                System.out.printf("Attempt1 %d of %d%n", ++attempts, MAX_ATTEMPTS);
                System.out.print("Enter Username: ");
                String username = scanner.nextLine();
                
                String password = getPassword(scanner, console);
               // enter the password and give 3 tries
                if (USERNAME.equals(username) && PASSWORD.equals(password)) {
                    System.out.println("\n✓ Login Successful!");
                    System.out.println("Welcome, " + username + "!");
                    break;
                } else {
                    System.out.println("\n✗ Invalid username or password!");
                    if (attempts < MAX_ATTEMPTS)
                        System.out.println("You have " + (MAX_ATTEMPTS - attempts) + " attempt(s) remaining.\n");
                    else
                        System.out.println("Maximum attempts reached. Account locked.\n");
                }
            }
        }
    }
// function to call the password
    private String getPassword(Scanner scanner, Console console) {
        if (console != null) {
            return new String(console.readPassword("Enter Password: "));
        } else {
            System.out.println("(Note: Password masking not available)");
            System.out.print("Enter Password: ");
            return scanner.nextLine();
        }
    }
}
