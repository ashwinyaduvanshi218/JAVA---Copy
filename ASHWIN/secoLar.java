4
package ASHWIN;
import java.util.Scanner;

public class secoLar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

       
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

   
        for (int i = 0; i < n; i++) {
            if (arr[i] > first) {
                second = first; 
                first = arr[i]; 
            } else if (arr[i] > second && arr[i] != first) {
                second = arr[i]; 
            }
        }

        if (second == Integer.MIN_VALUE)
            System.out.println("No second largest element found (all numbers may be same).");
        else
            System.out.println("Second largest number is: " + second);

        sc.close();
    }
}
