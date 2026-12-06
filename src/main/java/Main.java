import java.util.ArrayList; //Used to store matching equipment without needing a fixed list size
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    private static int option; // Declared outside methods because multiple methods need access

    public static void main(String[] args) {
        // Controls if the app should continue running;
        boolean running = true;

        // created and closed outside the while loop so we can use it continuously
        // throughout the app without closing it before the user is done.
        Scanner scan = new Scanner(System.in);
        // Allows the user to return to the main menu and select different muscle groups
        // without having to restart app
        while (running) {
            ArrayList<String[]> equipmentMatches = new ArrayList<>();

            printMenu();

            boolean goodInput = false;

            // Keeps on looping until the user enters a valid option between (0 - 6)
            while (!goodInput) {
                goodInput = chooseOption(scan);
            }

            // Exits the app before accessing the database if the user selects 0 in the main
            // menu
            if (option == 0) {
                running = false;
                break;
            }
            equipmentMatches = readEquipment();

            // -1 represents an invalid equipment selection
            int equipmentChoice = -1;
            // only requests an equipment selection if the matching equipment exists
            if (!equipmentMatches.isEmpty()) {
                // repeats until the user selects a valid equipment
                while (equipmentChoice == -1) {
                    equipmentChoice = chooseEquipment(scan, equipmentMatches);
                }

            }

            // If the user selects 0 restarts to the main menu, this while loop iteration
            // ends
            if (equipmentChoice == 0) {
                continue;
            }

            if (equipmentChoice > 0) {
                displayExcercises(equipmentChoice, equipmentMatches);

                // Ends the application after displaying the selected exercise.
                running = false;
            }

        }
        // closes only when app is done
        scan.close();
    }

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

    // This method takes in a Scanner so we can reuse the scanner
    // created in main instead of making a new one
    // It returns a boolean so the program knows to stop
    // looping after a valid input is entered

    public static boolean chooseOption(Scanner scan) {

        // I use a try-catch statement because a user
        // entering something that is not an integer would cause an error
        // Instead, I catch the exception and allow the
        // user to enter a new input

        if (!scan.hasNext()) {
            option = 0;
            System.out.println("No more input. Exiting application.");
            return true;
        }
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

    public static ArrayList<String[]> readEquipment() {

        // Array list of String arrays because each equipment entry
        // contains multiple pieces of information

        ArrayList<String[]> equipmentMatches = new ArrayList<>();
        // Uses a try catch as when opening a CSV file, if the file is not found it
        // throws an exception
        try {
            File equipmentDataBase = new File("src/main/resources/equipment.csv");
            Scanner fileScanner = new Scanner(equipmentDataBase);

            String muscleGroup = "";

            // Converting the option number, into a string to compare to the muscle group
            // column in the CSV file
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

            // Skips the header row because it only contains column names
            if (fileScanner.hasNextLine()) {
                fileScanner.nextLine();
            }

            // Keeps on looping through the csv file until the end of the file
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                // Splits the data into an array, since CSV information is separated by ","
                String[] parts = line.split(",");

                // Only adds equipment to the ArrayList if the row contains
                // five fields and the muscle group matches the user's selection
                if (parts.length == 5 && parts[1].equals(muscleGroup)) {
                    equipmentMatches.add(parts);
                }

            }

            System.out.println("=== Equipment for " + muscleGroup + "===");
            System.out.println(
                    "There are " + equipmentMatches.size() + " pieces of equipment found for your muscle group!");

            // loops through all equipment entries that match the selected muscle group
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
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Equipment file not found.");
        }

        // returns the matching equipment so other methods can access it, as the array
        // list in the method only exists inside this method.
        return equipmentMatches;
    }

    // Validates the users equipment selection using the number of matching
    // equipments as the upper limit
    // Returns 0 to go back to the main menu, and -1 for a invalid input
    public static int chooseEquipment(Scanner scan, ArrayList<String[]> equipmentMatches) {
        try {
            System.out.println("Select a machine  1 - " + equipmentMatches.size() + " or 0 to return to main menu");
            if (!scan.hasNext()) {
                return 0;
            }
            int equipmentOption = scan.nextInt();

            if (equipmentOption == 0) {
                System.out.println("Return to main menu!");
                return equipmentOption;
            } else if (equipmentOption > 0 && equipmentOption <= equipmentMatches.size()) {
                System.out.println("Your option was: " + equipmentOption);
                return equipmentOption;
            } else {
                System.out.println("Enter a valid machine number");
                return -1;
            }

        } catch (Exception e) {
            // Discards invalid input so the Scanner does not read it again.
            scan.nextLine();
            System.out.println("Input not recognized. Try again.");
            return -1;
        }

    }

    public static void displayExcercises(int equipmentChoice, ArrayList<String[]> equipmentMatches) {

        // Subtracts 1 because ArrayList indexes start at 0
        // while the equipment numbers displayed to the user start at 1.
        String[] selectEquipment = equipmentMatches.get(equipmentChoice - 1);

        System.out.println("\n=== SELECTED EQUIPMENT ===");
        System.out.println("Equipment: " + selectEquipment[0]);
        System.out.println("Muscle group: " + selectEquipment[1]);
        System.out.println("Description: " + selectEquipment[2]);
        System.out.println("Location: " + selectEquipment[3]);
        System.out.println("Exercise: " + selectEquipment[4]);
        System.out.println();
    }

}
