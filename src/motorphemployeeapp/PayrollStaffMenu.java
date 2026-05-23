package motorphemployeeapp;

public class PayrollStaffMenu {
    
    // Private instance variables to hold payroll-related data.
    // Encapsulated so they can only be accessed within this class.
    private String individualEmployeePayroll; // Stores payroll records for a single employee
    private String allEmployeePayroll; // Stores consolidated payroll records for all employees

    public static void processPayroll() {
        
        // Display the available choices to the user
        System.out.println("\nOptions:");
        System.out.println("1. Process payroll");
        System.out.println("2. Exit the program");
        // Prompt the user for their choice
        System.out.print("Choose an option: ");
    }
}
