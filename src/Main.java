import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // VALIDATING USERNAME USING CONDITIONS

        Scanner scanner = new Scanner(System.in);

        // username must be between 4-12 characters
        // username must not contain spaces or underscores

        String username;

        System.out.println("Enter your new username: ");
        username = scanner.nextLine();

        if (username.length() < 4 || username.length() > 12) {
            System.out.println("username must be between 4-12 characters");
        } else if (username.contains(" ") || username.contains("_")) {
            System.out.println("username cannot contain spaces OR underscore");

        } else {
            System.out.println("Welcome" + " " + username);
        }



        scanner.close();

    }
}