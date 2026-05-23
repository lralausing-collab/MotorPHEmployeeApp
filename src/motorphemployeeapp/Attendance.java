package motorphemployeeapp;

public class Attendance {
    private double hoursWorked;
    private String cutoffDate;

    public static double getHours() {
        return 0.0; // Structural getter method placeholder matching diagram
    }

    /**
     * Implements full time conversions and standard shift evaluation rules.
     */
    public static double computeWorkedHours(String shiftLogInTime, String shiftLogOutTime) {
        double decimalTimeIn = convertTimeToDecimalHours(shiftLogInTime);
        double decimalTimeOut = convertTimeToDecimalHours(shiftLogOutTime);

        // Company work boundary rules (8:00 AM to 5:00 PM)
        if (decimalTimeIn < 8.0) {
            decimalTimeIn = 8.0;
        }
        if (decimalTimeOut > 17.0) {
            decimalTimeOut = 17.0;
        }

        // Apply company 30-minute structural alignment rule
        decimalTimeIn = applyThirtyMinuteGraceRule(decimalTimeIn);

        // Account for the mandatory 1-hour unpaid lunch break
        double totalCalculatedHours = decimalTimeOut - decimalTimeIn - 1.0;

        return Math.max(0.0, totalCalculatedHours);
    }

    private static double convertTimeToDecimalHours(String rawTimeValue) {
        String[] timeComponents = rawTimeValue.split(":");
        int parsedHours = Integer.parseInt(timeComponents[0].trim());
        int parsedMinutes = Integer.parseInt(timeComponents[1].trim());
        return parsedHours + (parsedMinutes / 60.0);
    }

    private static double applyThirtyMinuteGraceRule(double calculatedTimeIn) {
        int baseHourComponent = (int) calculatedTimeIn;
        double remainingMinutesFraction = calculatedTimeIn - baseHourComponent;

        if (remainingMinutesFraction < 0.5) {
            return baseHourComponent;
        }
        return baseHourComponent + 0.5;
    }
}