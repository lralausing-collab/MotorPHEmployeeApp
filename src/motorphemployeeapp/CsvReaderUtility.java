package motorphemployeeapp;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class CsvReaderUtility {

    /**
     * Reads a CSV file line by line while securely bypassing the header text.
     */
    public static ArrayList<String[]> readCsvFile(String targetFileName) {
        ArrayList<String[]> parsedRecordsList = new ArrayList<>();
        String resolvedPath = automaticallyLocateFilePath(targetFileName);

        try (BufferedReader fileBufferReader = new BufferedReader(new FileReader(resolvedPath))) {
            String singleDataLine;
            boolean isHeaderRow = true;

            while ((singleDataLine = fileBufferReader.readLine()) != null) {
                // Safely skip the first index line to avoid header column mixing
                if (isHeaderRow) {
                    isHeaderRow = false;
                    continue;
                }
                String[] parsedRowData = parseCsvLineWithQuotes(singleDataLine);
                parsedRecordsList.add(parsedRowData);
            }
        } catch (IOException pathException) {
            System.out.println("Critical Error: Unable to extract data from system file -> " + targetFileName);
        }

        return parsedRecordsList;
    }

    private static String automaticallyLocateFilePath(String basicFileName) {
        if (new File(basicFileName).exists()) return basicFileName;
        if (new File("src/" + basicFileName).exists()) return "src/" + basicFileName;
        if (new File("src/MotorPHEmployeeApp/" + basicFileName).exists()) return "src/MotorPHEmployeeApp/" + basicFileName;
        return basicFileName;
    }

    private static String[] parseCsvLineWithQuotes(String targetLineText) {
        ArrayList<String> columnValuesList = new ArrayList<>();
        StringBuilder wordBuilderBuffer = new StringBuilder();
        boolean insideActiveQuotesBlock = false;

        for (int characterPosition = 0; characterPosition < targetLineText.length(); characterPosition++) {
            char inspectedCharacter = targetLineText.charAt(characterPosition);

            if (inspectedCharacter == '"') {
                insideActiveQuotesBlock = !insideActiveQuotesBlock;
            } else if (inspectedCharacter == ',' && !insideActiveQuotesBlock) {
                columnValuesList.add(wordBuilderBuffer.toString());
                wordBuilderBuffer.setLength(0); // Wipe string buffer for next column
            } else {
                wordBuilderBuffer.append(inspectedCharacter);
            }
        }
        columnValuesList.add(wordBuilderBuffer.toString());
        return columnValuesList.toArray(new String[0]);
    }
}