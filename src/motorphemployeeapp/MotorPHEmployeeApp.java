package motorphemployeeapp;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

public class MotorPHEmployeeApp {

    /*FILE PATH CONSTANTS:
       These store the file names for employee and attendance data.
       The program will try different locations if the file is not found.*/
    private static final String PATH_EMPLOYEE_DETAILS_FILE = "MotorPH_Employee Data - Employee Details.csv";
    private static final String PATH_ATTENDANCE_RECORD_FILE = "MotorPH_Employee Data - Attendance Record.csv";

    /*COLUMN INDEX CONSTANTS:These represent positions of important data inside CSV rows.*/
    private static final int INDEX_COLUMN_EMPLOYEE_ID = 0;
    private static final int INDEX_COLUMN_HOURLY_RATE = 18;

    public static void main(String[] args) {
        // Scanner used to read user input from console
        Scanner userConsoleScanner = new Scanner(System.in);

        try {
            // =========================
            // USER LOGIN INPUT
            // =========================
            System.out.print("Enter username: ");
            String enteredUsername = userConsoleScanner.nextLine().trim();

            System.out.print("Enter password: ");
            String enteredPassword = userConsoleScanner.nextLine().trim();

            /* LOGIN VALIDATION:Calls UserLogin class to verify credentials*/
              if (!UserLogin.verifyLogin(enteredUsername, enteredPassword)) {
                System.out.println("Incorrect username and/or password.");
                System.out.println("Program terminated.");
                System.exit(0);
            }

            // =========================
            // ROLE-BASED NAVIGATION
            // =========================
            // Directs user to the correct system flow based on username
            if ("employee".equals(enteredUsername)) {
                employeeWindow(userConsoleScanner);
            } else if ("payroll_staff".equals(enteredUsername)) {
                processPayrollStaffPortalFlow(userConsoleScanner);
            }

        } catch (Exception runtimeException) {
            // Handles unexpected system errors
            System.out.println("A system error occurred. Application shutting down.");
        } finally {
            // Always closes scanner to prevent memory leaks
            userConsoleScanner.close();
        }
    }

    // =========================================================
    // EMPLOYEE PORTAL FLOW
    // =========================================================
    // Handles employee menu options and displays employee details
    private static void employeeWindow(Scanner userConsoleScanner) {

        // Show menu options. Calls EmployeeMenu class to print option UI on console.
        EmployeeMenu.displayOption();

        // Read user choice safely
        int selectedOption = readValidatedIntegerChoice(userConsoleScanner);

        if (selectedOption == 1) {
            // Ask for employee number
            System.out.print("Enter Employee #: ");
            String enteredEmployeeNumber = userConsoleScanner.nextLine().trim();

            // Load employee data from CSV
            ArrayList<String[]> masterEmployeeList = readCsvSpreadsheetFile(PATH_EMPLOYEE_DETAILS_FILE);

            // Validate employee exists. Calls EmployeeMenu class to check matching IDs in the collection.
            if (EmployeeMenu.validateEmployee(enteredEmployeeNumber, masterEmployeeList)) {

                // Find the matching employee record
                String[] matchedRecord = findSingleEmployeeRecord(enteredEmployeeNumber, masterEmployeeList);

                if (matchedRecord != null) {
                    // Display employee details. Calls EmployeeMenu class to format array data onto the terminal.
                    EmployeeMenu.displayDetails(matchedRecord);
                }
            } else {
                System.out.println("Employee number does not exist.");
            }
        } else {
            System.out.println("Program terminated.");
        }
    }

    // =========================================================
    // PAYROLL STAFF PORTAL FLOW
    // =========================================================
    // Handles payroll processing for one or all employees
    private static void processPayrollStaffPortalFlow(Scanner userConsoleScanner) {

        System.out.println("\nWelcome, payroll staff!");

        // Show payroll menu. Calls PayrollStaffMenu class to draw operation options.
        PayrollStaffMenu.processPayroll();

        int structuralChoice = readValidatedIntegerChoice(userConsoleScanner);

        if (structuralChoice == 1) {

            // Sub-options menu
            System.out.println("\nSub-options:");
            System.out.println("1. One employee");
            System.out.println("2. All employees");
            System.out.println("3. Exit the program");
            System.out.print("Choose an option: ");

            int structuralSubChoice = readValidatedIntegerChoice(userConsoleScanner);

            // Load employee list
            ArrayList<String[]> masterEmployeeList = readCsvSpreadsheetFile(PATH_EMPLOYEE_DETAILS_FILE);

            switch (structuralSubChoice) {

                case 1 -> {
                    // Process ONE employee
                    System.out.print("Enter Employee #: ");
                    String enteredEmployeeNumber = userConsoleScanner.nextLine().trim();

                    String[] matchedRecord = findSingleEmployeeRecord(enteredEmployeeNumber, masterEmployeeList);

                    if (matchedRecord != null) {
                        EmployeeMenu.displayDetails(matchedRecord);
                        calculateAndDisplayAllPayrollPeriods(matchedRecord);
                    } else {
                        System.out.println("Employee number does not exist.");
                    }
                }

                case 2 -> {
                    // Process ALL employees
                    if (masterEmployeeList.isEmpty()) {
                        System.out.println("No records found.");
                        return;
                    }

                    for (String[] individualEmployeeRow : masterEmployeeList) {
                        
                        /*Loops sequentially, pulling profile layouts from EmployeeMenu class.*/
                        
                        EmployeeMenu.displayDetails(individualEmployeeRow);
                        calculateAndDisplayAllPayrollPeriods(individualEmployeeRow);
                    }
                }

                default -> System.out.println("Program terminated.");
            }

        } else {
            System.out.println("Program terminated.");
        }
    }

    // =========================================================
    // PAYROLL CALCULATION FUNCTION
    // =========================================================
    // Computes salary, deductions, and net pay per month
    private static void calculateAndDisplayAllPayrollPeriods(String[] employeeRecordRow) {

        // Load attendance data
        ArrayList<String[]> entireAttendanceLogs = readCsvSpreadsheetFile(PATH_ATTENDANCE_RECORD_FILE);

        String targetEmployeeId = employeeRecordRow[INDEX_COLUMN_EMPLOYEE_ID];

        // Convert hourly rate to double
        double parsedHourlyWageRate = Double.parseDouble(
                employeeRecordRow[INDEX_COLUMN_HOURLY_RATE].replace(",", "").replace("\"", "")
        );

        // Loop from June to December
        for (int productionMonth = 6; productionMonth <= 12; productionMonth++) {

            double accumulatedFirstCutoffHours = 0;
            double accumulatedSecondCutoffHours = 0;
            double accumulatedFirstCutoffGross = 0;
            double accumulatedSecondCutoffGross = 0;

            // Loop through attendance records
            for (String[] rawAttendanceRow : entireAttendanceLogs) {

                // Skip if not the same employee
                if (!rawAttendanceRow[0].equals(targetEmployeeId)) continue;

                // Extract date
                int recordMonth = Integer.parseInt(rawAttendanceRow[3].split("/")[0]);
                int recordDay = Integer.parseInt(rawAttendanceRow[3].split("/")[1]);
                int recordYear = Integer.parseInt(rawAttendanceRow[3].split("/")[2]);

                // Filter only 2024 and correct month
                if (recordYear != 2024 || recordMonth != productionMonth) continue;

                // Calls Attendance class to handle standard shift conversion mechanics.
                double dailyWorkedHours = Attendance.computeWorkedHours(rawAttendanceRow[4], rawAttendanceRow[5]);
                //Calls SalaryComputation class to multiply hours against rate.
                double dailyGrossEarnings = SalaryComputation.calculateGross(dailyWorkedHours, parsedHourlyWageRate);

                // Split into cutoff periods
                if (recordDay <= 15) {
                    accumulatedFirstCutoffHours += dailyWorkedHours;
                    accumulatedFirstCutoffGross += dailyGrossEarnings;
                } else {
                    accumulatedSecondCutoffHours += dailyWorkedHours;
                    accumulatedSecondCutoffGross += dailyGrossEarnings;
                }
            }

            // =========================
            // DEDUCTIONS CALCULATION
            // =========================
            double aggregatedMonthlyGrossSalary = accumulatedFirstCutoffGross + accumulatedSecondCutoffGross;
            
            //Government contribution: Calls SalaryDeduction class directly for statutory programmatic values.
            double sssCalculatedContribution = SalaryDeduction.calculateSSS(aggregatedMonthlyGrossSalary);
            double philHealthCalculatedContribution = SalaryDeduction.calculatePhilHealth(aggregatedMonthlyGrossSalary);
            double pagIbigCalculatedContribution = SalaryDeduction.calculatePagibig(aggregatedMonthlyGrossSalary);

            double evaluatedTaxableBaseIncome =
                    aggregatedMonthlyGrossSalary - (sssCalculatedContribution + philHealthCalculatedContribution + pagIbigCalculatedContribution);
            
            //Calculate witholding Tax. SalaryDeduction computes bracket values.
            double withholdingTaxCalculated = SalaryDeduction.calculateTax(evaluatedTaxableBaseIncome);
            
            //Total deduction sum. SalaryDeduction sums individual variables. 
            double totalAggregatedDeductions = SalaryDeduction.calculateDeductions(
                    sssCalculatedContribution,
                    philHealthCalculatedContribution,
                    pagIbigCalculatedContribution,
                    withholdingTaxCalculated
            );

            // Compute final net salary. Calls SalaryComputation class to subtract deductions from the 2nd cutoff gross.
            double finalNetPayoutSecondCutoff =
                    SalaryComputation.calculateNet(accumulatedSecondCutoffGross, totalAggregatedDeductions);

            // =========================
            // DISPLAY RESULTS
            // =========================
            String nameOfMonth = new String[]{
                    "", "", "", "", "", "", "June", "July", "August", "September", "October", "November", "December"
            }[productionMonth];

            System.out.println("----------------------------------------");
            System.out.printf("Payroll Period Report: %s 2024%n", nameOfMonth);
            System.out.printf("First Cutoff Gross Earnings   : %.2f PHP%n", accumulatedFirstCutoffGross);
            System.out.printf("Second Cutoff Gross Earnings  : %.2f PHP%n", accumulatedSecondCutoffGross);
            System.out.printf("Total Deductions              : %.2f PHP%n", totalAggregatedDeductions);
            System.out.printf("Net Pay (Second Cutoff)       : %.2f PHP%n", finalNetPayoutSecondCutoff);
            System.out.println("----------------------------------------");
        }
    }

    // =========================================================
    // FIND EMPLOYEE RECORD
    // =========================================================
    // Searches for a specific employee in the list
    private static String[] findSingleEmployeeRecord(String targetEmployeeId, ArrayList<String[]> completeEmployeeList) {
        for (String[] individualRow : completeEmployeeList) {
            if (individualRow[0].equals(targetEmployeeId)) {
                return individualRow;
            }
        }
        return null;
    }

    // =========================================================
    // INPUT VALIDATION FUNCTION
    // =========================================================
    // Ensures user enters a valid integer choice
    private static int readValidatedIntegerChoice(Scanner userConsoleScanner) {
        if (!userConsoleScanner.hasNextInt()) {
            System.out.println("Invalid input. Program will exit.");
            System.exit(0);
        }
        int userSelectionValue = userConsoleScanner.nextInt();
        userConsoleScanner.nextLine(); // clear buffer
        return userSelectionValue;
    }

    // =========================================================
    // CSV FILE READER FUNCTION
    // =========================================================
    // Reads CSV file and converts it into ArrayList<String[]>
    private static ArrayList<String[]> readCsvSpreadsheetFile(String specifiedTargetFileName) {

        ArrayList<String[]> historicalRecordsParsedList = new ArrayList<>();

        // Resolve correct file path
        String actualSystemResolvedFilePath = locateSystemEnvironmentFilePath(specifiedTargetFileName);

        try (BufferedReader fileRowReader = new BufferedReader(new FileReader(actualSystemResolvedFilePath))) {

            String readBufferLine;
            boolean isHeaderRecordRow = true;

            while ((readBufferLine = fileRowReader.readLine()) != null) {

                // Skip header row
                if (isHeaderRecordRow) {
                    isHeaderRecordRow = false;
                    continue;
                }

                // Split CSV line into columns
                historicalRecordsParsedList.add(splitCsvCharacterLineStrings(readBufferLine));
            }

        } catch (IOException fileSystemReadException) {
            System.out.println("Error reading file: " + specifiedTargetFileName);
        }

        return historicalRecordsParsedList;
    }

    // =========================================================
    // FILE PATH RESOLVER
    // =========================================================
    // Tries different folders to locate the file
    private static String locateSystemEnvironmentFilePath(String targetFileNameReference) {
        if (new File(targetFileNameReference).exists()) return targetFileNameReference;
        if (new File("src/" + targetFileNameReference).exists()) return "src/" + targetFileNameReference;
        if (new File("src/MotorPhPayrollSystem/" + targetFileNameReference).exists())
            return "src/MotorPhPayrollSystem/" + targetFileNameReference;
        return targetFileNameReference;
    }

    // =========================================================
    // CSV SPLITTER FUNCTION
    // =========================================================
    // Splits CSV lines correctly (handles quoted commas)
    private static String[] splitCsvCharacterLineStrings(String originalCsvDataLine) {

        ArrayList<String> segmentListValues = new ArrayList<>();
        StringBuilder stringBuildingBuffer = new StringBuilder();
        boolean insideQuotationMarkBlock = false;

        for (int textCharIndex = 0; textCharIndex < originalCsvDataLine.length(); textCharIndex++) {

            char currentEvaluatedChar = originalCsvDataLine.charAt(textCharIndex);

            if (currentEvaluatedChar == '"') {
                insideQuotationMarkBlock = !insideQuotationMarkBlock;

            } else if (currentEvaluatedChar == ',' && !insideQuotationMarkBlock) {
                segmentListValues.add(stringBuildingBuffer.toString());
                stringBuildingBuffer.setLength(0);

            } else {
                stringBuildingBuffer.append(currentEvaluatedChar);
            }
        }

        segmentListValues.add(stringBuildingBuffer.toString());
        return segmentListValues.toArray(new String[0]);
    }
}
