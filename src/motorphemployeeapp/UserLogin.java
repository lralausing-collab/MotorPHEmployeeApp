package motorphemployeeapp;

public class UserLogin {
 

    // Credentials based on MotorPH Requirement for users.
    private static final String employeeUsername = "employee";
    private static final String payrollStaffUsername = "payroll_staff";
    private static final String userPassword = "12345";

    /**
     * Verifies the user inputs against authorized credentials.
     */
    public static boolean verifyLogin(String enteredUsername, String enteredPassword) {
        System.out.println("Processing credential validation...");
        
        if (!userPassword.equals(enteredPassword)) {
            return false;
        }
        
        return employeeUsername.equals(enteredUsername) || 
               payrollStaffUsername.equals(enteredUsername);
    }
}
