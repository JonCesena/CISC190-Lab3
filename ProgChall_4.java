import java.util.Scanner;

/**
 * This program receives 3 test scores, averages them, then displayes the
 * average and associated letter grade.
 * @author Jon Cesena
 * @version v1.0
 * @since 3/8/2026
 */

public class ProgChall_4
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        
        int exam1, exam2, exam3;
        double avg;
        char grade;
        
        // Get exam score 1
        System.out.print("Enter exam score 1: ");
        exam1 = keyboard.nextInt();

        // Get exam score 2
        System.out.print("Enter exam score 2: ");
        exam2 = keyboard.nextInt();
        
        // Get exam score 3
        System.out.print("Enter exam score 3: ");
        exam3 = keyboard.nextInt();
        
        avg = (double)(exam1 + exam2 + exam3)/3;
        
        if (avg >= 90)
            grade = 'A';
            
        else if (avg >= 80)
            grade = 'B';
            
        else if (avg >= 70)
            grade = 'C';
            
        else if (avg >= 60)
            grade = 'D';
            
        else
            grade = 'F';
        
        System.out.println("With an avg score of " +
        String.format("%.1f", avg) +
        "\nYour grade is: " + grade);
    }
}