package Question5;


import java.util.Scanner;


/**
 * Write a description of class question5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter initial string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter a special character: ");
        String sp = sc.nextLine();
        char special = sp.charAt(0);

        StringBuilder sb = new StringBuilder();
        sb.append(s1);
        sb.append(s2);
        sb.append(num);
        sb.append(special);

        System.out.println("Final string: " + sb.toString());
        sc.close();
    }
}