import java.util.Scanner;

/**
 * This program reads three non-negative intergers. Then displays the 
 * numbers in increasing order.
 * @author Jon Cesena
 * @version v1.0
 * @since 3/8/2026
 */

public class Sorting
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        
        int n1, n2, n3;
        int min, mid, max;
        
        System.out.println("Enter 3 intergers to sort: ");
        
        n1 = keyboard.nextInt();
        n2 = keyboard.nextInt();
        n3 = keyboard.nextInt();
        
        //n1 is the smallest
        if (n1 <= n2 && n1 <= n3){
            min = n1;
            
            if (n2 <= n3){
                mid = n2;
                max = n3;
            }
            else{
                mid = n3;
                max = n2;
            }
            }
            //n2 is the smallest
            else if (n2 <= n3){
            min = n2;
            
            if (n1 <= n3){
                mid = n1;
                max = n3;
            }
            else{
                mid = n3;
                max = n1;
            }
            }
            //n3 is the smallest
            else{
            min = n3;
            
            if (n1 <= n2){
                mid = n1;
                max = n2;
            }
            else{
                mid = n2;
                max = n1;
            }
        }
        
        System.out.println("The sorted numbers are: " + 
            min + " " + 
            mid + " " + 
            max);
        
    }
}
