import java.util.Scanner;

public class ArrayRotationSimpleInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: take size of array
        System.out.print("Enter size of array (N): ");
        int N = sc.nextInt();

        int[] arr = new int[N];

        // Step 2: take array elements
        System.out.println("Enter " + N + " elements:");
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 3: take rotation count K
        System.out.print("Enter number of positions to rotate left (K): ");
        int K = sc.nextInt();

        // Step 4: normalize K (important if K >= N)
        K = K % N;

        // Step 5: create new array to store rotated elements
        int[] rotated = new int[N];

        // Step 6: fill new array with rotated elements
        for (int i = 0; i < N; i++) {
            rotated[i] = arr[(i + K) % N];
        }

        // Step 7: print rotated array
        System.out.print("Rotated Array: [");
        for (int i = 0; i < N; i++) {
            System.out.print(rotated[i]);
            if (i < N - 1)
                System.out.print(", ");
        }
        System.out.println("]");

        sc.close();
    }
}
