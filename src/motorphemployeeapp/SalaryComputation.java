package motorphemployeeapp;

public class SalaryComputation {
    private double grossSalary;
    private double netSalary;

    //Calculates the Gross Salary based on hours worked and the hourly pay rate.
    public static double calculateGross(double totalHoursWorked, double baseHourlyRate) {
        return totalHoursWorked * baseHourlyRate;
    }

    //Calculates the Net Salary (take-home pay) by subtracting deductions from the gross pay.
    public static double calculateNet(double specificCutoffGross, double aggregatedTotalDeductions) {
        return specificCutoffGross - aggregatedTotalDeductions;
    }
}
