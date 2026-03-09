import java.util.Scanner;

/**
 * This program reads a date from the user and tests wheather
 * it is a valid date. Then displays a message saying wheather
 * it is valid or not, and if not why.
 * @author Jon Cesena
 * @version v1.0
 * @since 3/8/2026
 */

public class ValidDate
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        keyboard.useDelimiter("/");
        
        int month, day, year;
        String temp, output;
        output = null;
        boolean isValid = false;
        
        System.out.println("Enter a date in mm/dd/yyyy format: ");
        
        
        month = keyboard.nextInt();
        day = keyboard.nextInt();
        
        temp = keyboard.nextLine().substring(1);
        year = Integer.parseInt(temp);
        
        // Check if month is between 1 and 12
        if (month < 1 || month > 12){
            isValid = false;
            output = "Month must be 1 to 12.";
        }
        
        // Check if days are between 1 and 31
        if (day < 1){
            output = "Can't have less than 1 day in a month.";
        }
        else if (day > 31){
            output = "Can't have greater than 31 days in a month.";
        }
        
        // Check if days are valid based on month
        else{
            switch(month){
                
                // Months with 31 days
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    isValid = true;
                break;
                
                // Months with 30 days
                case 4:
                case 6:
                case 9:
                case 11:
                    if (day > 30){
                        output = "Can't have greater than 30 days in this month";
                    }
                    else{
                        isValid = true;
                    }
                break;
                
                // Check for leap year
                case 2:
                    boolean isLeapYear = false;
                    
                    if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)){
                        isLeapYear = true;
                    }
                    
                    if (isLeapYear){
                        if (day <= 29){
                                isValid = true;
                            }
                            else{
                                output = "Can't have more than 29 days in this month.";
                            }
                    }
                    
                    if (!isLeapYear){
                        if (day > 28){
                            output = "Can't have 29 or more days in a non-leap year.";
                        }
                        else{
                            isValid = true;
                        }
                    }
            }
        }
        
        // Print valid or print not valid and reason.
        if (isValid){
            output = (month + "/" + day + "/" + year + " is valid.");
            System.out.println(output);
        }
        else{
            System.out.println(month + "/" + day + "/" + year + " is not valid.");
            System.out.println(output);
        }
    }
}
