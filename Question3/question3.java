package Question3;


import java.util.Scanner;


/**
 * Write a description of class question3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question3
{

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.print("Enter an index: ");
        int idx = sc.nextInt();
        sc.nextLine();

        if (idx >= 0 && idx < text.length())
        {
            char ch = text.charAt(idx);
            System.out.println("Character at index " + idx + ": " + ch);
        }
        else
        {
            System.out.println("Invalid index");
        }

        System.out.print("Enter a character to find: ");
        String charInput = sc.nextLine();
        char target = charInput.charAt(0);

        int firstPos = text.indexOf(target);
        System.out.println("First occurrence index: " + firstPos);

        System.out.print("Enter a word to check: ");
        String word = sc.nextLine();

        if (text.contains(word))
        {
            System.out.println("Word found at index: " + text.indexOf(word));
        }
        else
        {
            System.out.println("Word not found");
        }

        sc.close();
    }
}