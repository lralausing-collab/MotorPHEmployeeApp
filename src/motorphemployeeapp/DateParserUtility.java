package motorphemployeeapp;

public class DateParserUtility {

    public static int getMonthFromDate(String rawStringDate) {
        return Integer.parseInt(rawStringDate.split("/")[0]);
    }

    public static int getDayFromDate(String rawStringDate) {
        return Integer.parseInt(rawStringDate.split("/")[1]);
    }

    public static int getYearFromDate(String rawStringDate) {
        return Integer.parseInt(rawStringDate.split("/")[2]);
    }

    /**
     * Translates a raw array number position to its clear standard text representation.
     */
    public static String getMonthName(int numericMonthSequenceValue) {
        String[] calendarMonthsList = {
            "", "", "", "", "", "", 
            "June", "July", "August", "September", "October", "November", "December"
        };
        return calendarMonthsList[numericMonthSequenceValue];
    }
}