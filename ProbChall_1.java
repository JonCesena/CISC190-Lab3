import java.util.Scanner;

/**
 * 
 * @author (your name)
 * @version v1.0
 * @since 3/8/2026
 */

public class ProbChall_1
{
    public static void main(String[] args)
    {
        int number;
                
        Scanner keyboard = new Scanner(System.in);
                
        System.out.print("Enter 1, 2, or 3: ");
            number = keyboard.nextInt();
                
        switch (number)
        {
            case 1:
                System.out.println("You entered 1.");
                break;
            case 2:
                System.out.println("You entered 2.");
                break;
            case 3:
                System.out.println("you entered 3.");
                break;
            default:
                System.out.println("That's not 1, 2, or 3!");
        }
    }
}