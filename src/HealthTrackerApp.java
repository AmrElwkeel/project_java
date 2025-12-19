import java.util.ArrayList;
import java.util.Scanner;
 
public class HealthTrackerApp {

    
    // CLASS ATTRIBUTES
    
 
    private static ArrayList<HealthRecord> records = new ArrayList<>();

    /**
     * Scanner object for reading user input from the console.
     */
    private static Scanner scanner = new Scanner(System.in);

    
    // MAIN METHOD - ENTRY POINT
    
 
    public static void main(String[] args) {
        // Display application header with SDG 3 reference
        System.out.println("=================================================");
        System.out.println("        SMART HEALTH TRACKER                ");
        System.out.println("   SDG 3: Good Health and Well-being        ");
        System.out.println("=================================================");
        System.out.println();

        int choice;  // Variable to store user's menu choice

        // Main application loop - continues until user chooses to exit
        do {
            displayMenu();  // Show menu options
            choice = getIntInput("Enter your choice: ");  // Get user's choice

            // Process user's choice using switch statement
            switch (choice) {
                case 1:
                    addActivityRecord();  // Add new activity record
                    break;
                case 2:
                    addDietRecord();      // Add new diet record
                    break;
                case 3:
                    viewAllRecords();     // Display all records
                    break;
                case 4:
                    viewHealthSummary();  // Show health summary
                    break;
                case 5:
                    // Exit message
                    System.out.println("\n====================================");
                    System.out.println("  Thank you for using Smart Health Tracker! ");
                    System.out.println("  Stay healthy and keep tracking!           ");
                    System.out.println("");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
            }
        } while (choice != 5);  // Continue until user chooses exit (5)

        scanner.close();  // Close the scanner to prevent resource leak
    }

    
    // MENU DISPLAY METHOD
 
    private static void displayMenu() {
        System.out.println("\n=================MAIN MENU ====================");
        System.out.println("  1. Add Activity Record (Steps)         ");
        System.out.println("  2. Add Diet Record (Calories)          ");
        System.out.println("  3. View All Records                    ");
        System.out.println("  4. View Health Summary                 ");
        System.out.println("  5. Exit                                ");
        System.out.println("================================================");
    }

    
    // ADD ACTIVITY RECORD - OBJECT INSTANTIATION
 
    private static void addActivityRecord() {
        System.out.println("\n--- Add Activity Record ---");

        // Get input from user
        String date = getStringInput("Enter date (DD/MM/YYYY): ");
        int steps = getIntInput("Enter steps walked: ");

        // OBJECT INSTANTIATION - Creating a new ActivityRecord object
        // The constructor is called with the provided date and steps
        ActivityRecord activity = new ActivityRecord(date, steps);

        // Add the new record to the ArrayList
        // This works because ActivityRecord IS-A HealthRecord (inheritance)
        records.add(activity);

        System.out.println("\n✓ Activity record added successfully!");

        // Display the newly created record
        activity.displayRecord();
    }

    
    // ADD DIET RECORD - OBJECT INSTANTIATION
 
    private static void addDietRecord() {
        System.out.println("\n--- Add Diet Record ---");

        // Get input from user
        String date = getStringInput("Enter date (DD/MM/YYYY): ");
        int calories = getIntInput("Enter calories consumed: ");

        // OBJECT INSTANTIATION - Creating a new DietRecord object
        // The constructor is called with the provided date and calories
        DietRecord diet = new DietRecord(date, calories);

        // Add the new record to the ArrayList
        // This works because DietRecord IS-A HealthRecord (inheritance)
        records.add(diet);

        System.out.println("\n✓ Diet record added successfully!");

        // Display the newly created record
        diet.displayRecord();
    }

    
    // VIEW ALL RECORDS - POLYMORPHISM DEMONSTRATION
    
 
    private static void viewAllRecords() {
        System.out.println("\n =========== ALL HEALTH RECORDS ================");

        // Check if there are any records to display
        if (records.isEmpty()) {
            System.out.println("  No records found. Start tracking your health!");
            System.out.println("================================================");
            return;
        }

        System.out.println("  Total Records: " + records.size());
        System.out.println("====================================== \n");

        // POLYMORPHISM IN ACTION:
        // Loop through all records using parent class reference
        for (HealthRecord record : records) {
            // The correct overridden displayRecord() method is called
            // based on the actual object type (ActivityRecord or DietRecord)
            record.displayRecord();
            System.out.println();  // Add spacing between records
        }
    }

    
    // VIEW HEALTH SUMMARY - USING INSTANCEOF FOR TYPE CHECKING
    
 
    private static void viewHealthSummary() {
        System.out.println("\n--- Health Summary ---");

        // Check if there are any records
        if (records.isEmpty()) {
            System.out.println("No records to summarize. Add some records first!");
            return;
        }

        // Variables to accumulate totals
        int totalSteps = 0;
        int totalCaloriesConsumed = 0;
        double totalCaloriesBurned = 0;
        int activityCount = 0;
        int dietCount = 0;

        // Process each record
        for (HealthRecord record : records) {
            // Check if the record is an ActivityRecord using 'instanceof'
            if (record instanceof ActivityRecord) {
                // Type cast to ActivityRecord to access specific methods
                ActivityRecord aRecord = (ActivityRecord) record;
                totalSteps += aRecord.getSteps();
                totalCaloriesBurned += aRecord.getCaloriesBurned();
                activityCount++;
            }
            // Check if the record is a DietRecord
            else if (record instanceof DietRecord) {
                // Type cast to DietRecord to access specific methods
                DietRecord dr = (DietRecord) record;
                totalCaloriesConsumed += dr.getCalories();
                dietCount++;
            }
        }

        // Display the summary report
        System.out.println("------------------------------");
        System.out.println("==== HEALTH SUMMARY REPORT === ");
        System.out.println("-------------------------------");
        System.out.println(" ACTIVITY TRACKING ");
        System.out.println(" ------------------");
        System.out.printf("====Activity Records: %-23d  ||%n", activityCount);
        System.out.printf("====Total Steps: %-28d ||%n", totalSteps);
        System.out.printf("====Calories Burned: %-21.2f kcal ||%n", totalCaloriesBurned);
        System.out.println("--------------------------------");
        System.out.printf("Diet Records: %-27d %n", dietCount);
        System.out.printf(" Total Calories Consumed: %-13d kcal %n", totalCaloriesConsumed);
        System.out.println("-----------------------------------------------");
        System.out.println("==== NET BALANCE ====");
        System.out.println("=== --------------------------- == ");
        double netCalories = totalCaloriesConsumed - totalCaloriesBurned;
        System.out.printf("  Net Calories: %-24.2f kcal || %n", netCalories);

        // Provide health feedback based on net calories
        if (netCalories < 0) {
            System.out.println("  Status: Calorie Deficit (Weight Loss)     ");
        } else if (netCalories <= 500) {
            System.out.println("  Status: Balanced (Maintenance)            ");
        } else {
            System.out.println("  Status: Calorie Surplus (Weight Gain)     ");
        }
        System.out.println("");
    }

    
    // HELPER METHOD - INTEGER INPUT WITH VALIDATION

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    
    // HELPER METHOD - STRING INPUT

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}