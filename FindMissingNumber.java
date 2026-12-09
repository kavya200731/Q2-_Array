import java.util.Scanner;

public class FindMissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " numbers from 1 to " + (n + 1) + ", with one missing:");
        int missing = n + 1;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            missing ^= i + 1;
            missing ^= arr[i];
        }

        System.out.println("Missing number: " + missing);
        sc.close();
    }
}
