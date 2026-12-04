import java.util.ArrayList; //Used to store matching equipment without needing a fixed list size
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    private static int option; // Declared outside methods because multiple methods need access

    public static void main(String[] args) {

        boolean running = true;
        Scanner scan = new Scanner(System.in);
        while (running) {
            ArrayList<String[]> equipmentMatches = new ArrayList<>();

            printMenu();

            boolean goodInput = false;

            // Keeps on looping until the user enters a valid option between (0 - 6)
            while (!goodInput) {
                goodInput = chooseOption(scan);
            }

            // only go on to read the database if the option is not zero (quit)
            if (option == 0) {
                running = false;
                break;
            }
            equipmentMatches = readEquipment();

            int excerciseChoise = -1;
            if (!equipmentMatches.isEmpty()) {
                while (excerciseChoise == -1) {
                    excerciseChoise = choseEquipment(scan, equipmentMatches);
                }

            }

            if (excerciseChoise == 0) {
                continue;
            }

        }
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
        // entering something that is not a integer would cause an error
        // Instead, I catch the exception and allow the
        // user to enter a new input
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
                System.out.println("Exercise : " + equipment[4]);
                System.out.println("");
                System.out.println("");
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Equipment file not found.");
        }

        return equipmentMatches;
    }

    public static int choseEquipment(Scanner scan, ArrayList<String[]> equipmentMatches) {
        try {
            System.out.println("Select a machine  1 - " + equipmentMatches.size() + " or 0 to return to main menu");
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
            scan.nextLine();
            System.out.println("Input not recognized. Try again.");
            return -1;
        }

    }

}
