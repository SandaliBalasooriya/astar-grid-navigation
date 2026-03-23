import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

// Main class of the program
public class Main {
    public static void main(String[] args) {
        // Creating a scanner object to read input from the console
        Scanner scanner = new Scanner(System.in);
        // Welcoming users to the program
        System.out.println("=== Welcome to the Path Finding Program ===");
        System.out.println("This simulation helps you find paths avoiding obstacles on a grid.");

        // Asking the user to choose between manual data entry or reading from a file
        String choice = getUserChoice(scanner, "MF");

        try {
            // Initialize simulation as null; will be set based on user choice
            PathfindingSimulation simulation = null;

            // Process the user's choice
            switch (choice) {
                case "M":
                    // For manual input, collect data from user
                    SimpleStringList configLines = new SimpleStringList(10);
                    collectDataManually(scanner, configLines);
                    String tempFilePath = "temp_config.txt";
                    // Write the collected data into a temporary file
                    writeLinesToFile(configLines, tempFilePath);
                    // Initialize the simulation with the temporary file path
                    simulation = new PathfindingSimulation(tempFilePath);
                    break;
                case "F":
                    // For file input, ask for the file path
                    System.out.println("Enter the full path to the configuration file:");
                    String filePath = scanner.nextLine().trim();
                    // Initialize the simulation with the provided file path
                    simulation = new PathfindingSimulation(filePath);
                    break;
                default:
                    // Handle unexpected input
                    System.out.println("Unexpected choice. This should never happen.");
                    break;
            }

            // If the simulation object was successfully created, execute the simulation
            if (simulation != null) {
                simulation.executeSimulation();
            }
        } catch (IOException e) {
            // Catch and print out any IOExceptions that occur
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            // Catch and print out any unexpected exceptions
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Method to get the user's choice for data entry method
    private static String getUserChoice(Scanner scanner, String validChoices) {
        String input;
        while (true) {
            System.out.println("How would you like to set up the simulation environment?");
            System.out.println("Enter 'M' for manual data entry or 'F' to fetch from a text file:");
            input = scanner.nextLine().trim().toUpperCase();
            // Return the input if it's valid
            if (validChoices.contains(input)) {
                return input;
            }
            // Prompt again if the input is invalid
            System.out.println("Invalid choice. Please enter 'M' for Manual or 'F' for File.");
        }
    }

    // Method to collect grid configuration data manually from the user
    private static void collectDataManually(Scanner scanner, SimpleStringList configLines) {
        System.out.println("\n--- Manual Data Entry ---");
        // Get grid size, start position, goal position, and obstacles from the user
        configLines.add(getValidatedInput(scanner, "Enter the grid dimensions (rows columns):", "\\d+ \\d+"));
        configLines.add(getValidatedInput(scanner, "Enter the starting position (row column):", "\\d+ \\d+"));
        configLines.add(getValidatedInput(scanner, "Enter the goal position (row column):", "\\d+ \\d+"));

        // Get the number of obstacles
        String obstacleCountStr = getValidatedInput(scanner, "Enter the number of obstacles:", "\\d+");
        int obstacleCount = Integer.parseInt(obstacleCountStr);
        configLines.add(obstacleCountStr);

        // Get the position of each obstacle
        for (int i = 0; i < obstacleCount; i++) {
            System.out.println("Obstacle " + (i + 1) + " of " + obstacleCount);
            configLines.add(getValidatedInput(scanner, "Enter obstacle position (row column):", "\\d+ \\d+"));
        }
    }

    // Method to validate user input against a specified pattern
    private static String getValidatedInput(Scanner scanner, String prompt, String regex) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            // Return the input if it matches the regex pattern
            if (input.matches(regex)) {
                return input;
            }
            // Prompt again if the input does not match the pattern
            System.out.println("Invalid input. Please follow the specified format.");
        }
    }

    // Method to write collected data lines to a file
    private static void writeLinesToFile(SimpleStringList lines, String filePath) throws IOException {
        // Open the file and write each line from the SimpleStringList to the file
        try (FileWriter writer = new FileWriter(filePath)) {
            for (int i = 0; i < lines.size(); i++) {
                writer.write(lines.get(i) + "\n");
            }
        }
    }
}
