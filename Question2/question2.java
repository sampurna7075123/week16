package Question2;

import java.util.Scanner;

/**
 * Write a description of class question2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String trimmed = input.trim();
        System.out.println("Trimmed: " + trimmed);

        int end = 10;
        if (trimmed.length() < 10)
        {
            end = trimmed.length();
        }
        String firstTen = trimmed.substring(0, end);
        System.out.println("First 10 characters: " + firstTen);

        String[] words;
        if (trimmed.isEmpty())
        {
            words = new String[0];
        }
        else
        {
            words = trimmed.split("\\s+");
        }

        for (int i = 0; i < words.length; i++)
        {
            System.out.println(words[i]);
        }

        sc.close();
    }
}