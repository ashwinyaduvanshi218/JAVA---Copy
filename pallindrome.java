
import java.util.Scanner;

public class pallindrome {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Remove spaces and convert to lowercase
        str = str.replaceAll(" ", "").toLowerCase();

        // Reverse the string
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev +=str.charAt(i);
        }

        // Check palindrome
        if (str.equals(rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");

        sc.close();
    }
}
