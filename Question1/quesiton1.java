package Question1;



 import java.util.Scanner;

/**
 * Write a description of class quesiton1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class quesiton1
{
    private int x;

     public static void main(String[] args)
     {
         Scanner sc = new Scanner(System.in);

         System.out.print("Enter first string: ");
         String s1 = sc.nextLine();

         System.out.print("Enter second string: ");
         String s2 = sc.nextLine();

         String combined = s1.concat(s2);
         System.out.println("Combined string: " + combined);

         System.out.print("Enter third string to compare: ");
         String s3 = sc.nextLine();

         if (combined.equals(s3))
         {
             System.out.println("The combined string is equal to the third string.");
         }
         else
         {
             System.out.println("The combined string is NOT equal to the third string.");
         }

         sc.close();
     }
}