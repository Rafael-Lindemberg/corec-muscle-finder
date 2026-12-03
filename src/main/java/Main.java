import java.util.ArrayList; //Used so I can create lists that I dont necessarly know the size of, ararys have that limitation
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    private static int option; // Declared outside methods because more then 1 method uses it.

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        printMenu();

        boolean goodInput = false;
        // Keeps on looping untill a user inputs a valid input such as (0 - 6)
        while (!goodInput) {
            goodInput = chooseOption(scan);
        }

        // only read it if the option is not zero (zero is quit)
        if (option != 0) {
            readEquipment();
        }

        scan.close();
    }

    // I chose to make a sepearte method to print for organization purposes.

    public static void printMenu() {
        // Prints the interface of options to the terminal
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

    // This method returns a boolean which and takes in a scanner so we can use the
    // scanner used in main instead of creating a new one,
    // and it returns a boolean so the program know when to stop looping the while
    // loop, when a valid input is typed.

    public static boolean chooseOption(Scanner scan) {
        // I use a try, catch statement because a user inputing something that is not a
        // integer to option would cause the program to crash, instead
        // I decide to catch the error and allow the user to instead type in a new
        // input.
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

        } catch (Exception e) { // Catches any
            scan.nextLine();
            System.out.println("Input not recognized. Try again.");
            return false;
        }

    }

    public static void readEquipment() {
        try {
            File equipmentDataBase = new File("src/main/resources/equipment.csv");
            Scanner fileScanner = new Scanner(equipmentDataBase);

            String muscleGroup = "";

            switch (option) {
                case 1:
                    muscleGroup = "Chest";
                    break;
                case 2:
                    muscleGroup = "Back";
                    break;
                case 3:
                    muscleGroup = "Biceps";
                    break;
                case 4:
                    muscleGroup = "Triceps";
                    break;
                case 5:
                    muscleGroup = "Shoulders";
                    break;
                case 6:
                    muscleGroup = "Legs";
                    break;
            }

            // for the header row or any other rows that might be wrong.
            if (fileScanner.hasNextLine()) {
                fileScanner.nextLine();
            }
            ArrayList<String[]> equipmentMatches = new ArrayList<>();

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");

                if (parts.length == 5 && parts[1].equals(muscleGroup)) {
                    equipmentMatches.add(parts);
                }

            }

            System.out.println("=== Equipment for " + muscleGroup + "===");
            System.out.println("There are " + equipmentMatches.size() + " equipments found for your muscle group!");

            for (int i = 0; i < equipmentMatches.size(); i++) {
                String[] equipment = equipmentMatches.get(i);

                System.out.println("MACHINE " + (i + 1) + " INFO");
                System.out.println("");
                System.out.println("Equipment  name: " + equipment[0]);
                System.out.println("");
                System.out.println("Description: " + equipment[2]);
                System.out.println("");
                System.out.println("Location and quantity of machines : " + equipment[3]);
                System.out.println("");
                System.out.println("Excercise : " + equipment[4]);
                System.out.println("");
                System.out.println("");
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Equipment file not found.");
        }
    }
}
