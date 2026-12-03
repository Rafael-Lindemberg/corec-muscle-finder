import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    private static int option;

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        printMenu();
        boolean goodInput = false;

        while (!goodInput) {
            goodInput = chooseOption(scan);
        }

        scan.close();
    }

    public static void printMenu() {
        System.out.println(
                "=== CoRec Muscle-to-Machine Finder ===\n" +
                        "Select a muscle group:\n" +
                        "1. Chest\n" +
                        "2. Back\n" +
                        "3. Biceps\n" +
                        "4. Triceps\n" +
                        "5. Shoulders\n" +
                        "6. Legs\n" +
                        "0. Exit\n" +
                        "Enter your choice:");
    }

    public static boolean chooseOption(Scanner scan) {
        try {
            option = scan.nextInt();

            if (option == 0) {
                System.out.println("Goodbye!");
                return true;
            } else if (option >= 1 && option <= 6) {
                System.out.println("Your option was: " + option);
                return true;
            } else {
                System.out.println("Enter a number (0 - 6)");
                return false;
            }

        } catch (Exception e) {
            scan.nextLine();
            System.out.println("Input not recognized. Try again.");
            return false;
        }
    }
}
