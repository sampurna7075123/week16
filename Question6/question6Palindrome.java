package Question6;

import java.util.Scanner;

public class question6Palindrome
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

        if (text.equals(reversed))
        {
            System.out.println("The string is a palindrome");
        }
        else
        {
            System.out.println("The string is not a palindrome");
        }

        sc.close();
    }
}
