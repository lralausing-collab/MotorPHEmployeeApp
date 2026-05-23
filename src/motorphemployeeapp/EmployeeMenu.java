package motorphemployeeapp;

public class EmployeeMenu {
    private String inputNumber;

    
    /*
     Prints the primary employee self-service options to the console.
     Being static, this can be called directly without creating an EmployeeMenu object.
    */
    public static void displayOption() {
        System.out.println("\nOptions:");
        System.out.println("1. Enter your employee number");
        System.out.println("2. Exit the program");
        System.out.print("Choose an option: ");
    }

    public static boolean validateEmployee(String employeeNumberToCheck, java.util.ArrayList<String[]> completeEmployeeList) {
        // Iterate through each String array (row) in the list
        for (String[] individualEmployeeRow : completeEmployeeList) {
            if (individualEmployeeRow[0].equals(employeeNumberToCheck)) {
                return true;
            }
        }
        return false;
    }

    public static void displayDetails(String[] targetedEmployeeRecord) {
        System.out.println();
        System.out.println("========================================");
        System.out.printf("%-20s : %s%n", "Employee #", targetedEmployeeRecord[0]);
        System.out.printf("%-20s : %s, %s%n", "Employee Name", targetedEmployeeRecord[1], targetedEmployeeRecord[2]);
        System.out.printf("%-20s : %s%n", "Birthday", targetedEmployeeRecord[3]);   
        System.out.println("========================================");
    }
}
