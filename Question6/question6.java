package Question6;


import java.util.Scanner;


/**
 * Write a description of class question6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--)
        {
            reversed = reversed + text.charAt(i);
        }

        System.out.println("Reversed string: " + reversed);
        sc.close();
    }
}