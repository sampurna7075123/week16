package Question4;


import java.util.Scanner;


/**
 * Write a description of class question4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());

        String[] parts = text.trim().split("\\s+");
        String title = "";

        if (text.trim().isEmpty())
        {
            title = "";
        }
        else
        {
            for (int i = 0; i < parts.length; i++)
            {
                String w = parts[i].toLowerCase();
                String first = w.substring(0, 1).toUpperCase();
                String rest = "";
                if (w.length() > 1)
                {
                    rest = w.substring(1);
                }
                title = title + first + rest;
                if (i != parts.length - 1)
                {
                    title = title + " ";
                }
            }
        }

        System.out.println("Title Case: " + title);
        sc.close();
    }
}