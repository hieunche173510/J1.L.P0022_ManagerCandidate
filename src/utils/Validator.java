/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 * Utility class for user input validation.
 *
 * @author win
 */
public class Validator {

    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * Private constructor to prevent utility class instantiation.
     */
    private Validator() {

    }

    /**
     * Reads an integer within a specified range from the console.
     *
     * @param messageInfo the message prompt
     * @param messsageErrorOutOfRange the error message for range out of bound
     * @param messageErrorNumber the error message for invalid number formats
     * @param min the minimum value constraint
     * @param max the maximum value constraint
     * @return the valid integer entered by the user
     */
    public static int getInt(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorNumber, int min, int max) {
        // Loop until a valid integer is parsed and verified within range
        do {
            try {
                System.out.print(messageInfo);
                int number = Integer.parseInt(SCANNER.nextLine());
                // Validate if number is within min and max limits
                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println(messsageErrorOutOfRange);
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        } while (true);
    }

    /**
     * Reads a double within a specified range from the console.
     *
     * @param messageInfo the message prompt
     * @param messsageErrorOutOfRange the error message for range out of bound
     * @param messageErrorNumber the error message for invalid number formats
     * @param min the minimum value constraint
     * @param max the maximum value constraint
     * @return the valid double entered by the user
     */
    public static double getDouble(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorNumber, double min, double max) {
        // Loop until a valid double is parsed and verified within range
        do {
            try {
                System.out.print(messageInfo);
                double number = Double.parseDouble(SCANNER.nextLine());
                // Validate if number is within min and max limits
                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println(messsageErrorOutOfRange);
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        } while (true);
    }

    /**
     * Reads a non-empty string that matches a specified regular expression pattern.
     *
     * @param messageInfo the message prompt
     * @param messageError the error message for unmatched patterns
     * @param REGEX the regular expression pattern to validate against
     * @return the valid string matching pattern
     */
    public static String getString(String messageInfo, String messageError, final String REGEX) {
        // Loop until input matches the expected regex pattern
        do {
            System.out.print(messageInfo);
            String str = SCANNER.nextLine();
            // Match input against regex parameter
            if (str.matches(REGEX)) {
                return str;
            }
            System.out.println(messageError);
        } while (true);
    }

    /**
     * Reads a valid date from the console using the given format pattern.
     *
     * @param messageInfo the message prompt
     * @param messageErrorDate the error message for invalid dates
     * @param REGEX the date format pattern (e.g. dd/MM/yyyy)
     * @return the valid Date object parsed
     */
    public static Date getDate(String messageInfo,
            String messageErrorDate, final String REGEX) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(REGEX);
        dateFormat.setLenient(false);
        // Loop until a valid date is successfully parsed
        do {
            System.out.print(messageInfo);
            try {
                Date date = dateFormat.parse(SCANNER.nextLine());
                return date;
            } catch (ParseException e) {
                System.out.println(messageErrorDate);
            }
        } while (true);
    }

    /**
     * Reads an integer for updates, allowing empty input (defaulting to 0) or values within range.
     *
     * @param messageInfo the message prompt
     * @param messsageErrorOutOfRange the error message for out of range bounds
     * @param messageErrorNumber the error message for invalid number format
     * @param min the minimum limit
     * @param max the maximum limit
     * @return the integer input value, or 0 if input was empty
     */
    public static int getIntUpdate(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorNumber, int min, int max) {
        // Loop for input: return 0 if empty/spaces, otherwise validate range
        do {
            try {
                System.out.print(messageInfo);
                String string = SCANNER.nextLine();
                // Check if the input string is empty
                if (string.trim().isEmpty()) {
                    return 0;
                }
                int number = Integer.parseInt(string);
                // Validate if number is within bounds
                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println(messsageErrorOutOfRange);
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        } while (true);
    }

    /**
     * Reads a string for updates matching a regex, allowing empty input.
     *
     * @param messageInfo the message prompt
     * @param messageError the error message for pattern failures
     * @param REGEX the regular expression pattern
     * @return the valid matched string, or empty if input was empty
     */
    public static String getStringUpdateRegex(String messageInfo, String messageError, final String REGEX) {
        // Loop for updating a string: return empty if blank, otherwise validate regex
        do {
            System.out.print(messageInfo);
            String str = SCANNER.nextLine();
            // Check if string is empty
            if (str.trim().isEmpty()) {
                return str.trim();
            }
            // Validate input string match with regex
            if (str.matches(REGEX)) {
                return str;
            }
            System.out.println(messageError);
        } while (true);
    }

    /**
     * Reads a trimmed string for updates.
     *
     * @param messageInfo the message prompt
     * @return the trimmed user input string
     */
    public static String getStringUpdate(String messageInfo) {
        System.out.print(messageInfo);
        String str = SCANNER.nextLine();
        // Return trimmed string
        return str.trim();
    }

    /**
     * Reads a date for updates, allowing empty input (returning null).
     *
     * @param messageInfo the message prompt
     * @param messageErrorDate the error message for invalid dates
     * @param REGEX the date format pattern
     * @return the parsed Date object, or null if input was empty
     */
    public static Date getDateUpdate(String messageInfo,
            String messageErrorDate, final String REGEX) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(REGEX);
        dateFormat.setLenient(false);
        // Loop for updating a date: return null if blank, otherwise parse and validate date format
        do {
            System.out.print(messageInfo);
            try {
                String string= SCANNER.nextLine();
                // Return null if empty
                if(string.trim().isEmpty()){
                    return null;
                }
                Date date = dateFormat.parse(string);
                return date;
            } catch (ParseException e) {
                System.out.println(messageErrorDate);
            }
        } while (true);
    }
}
