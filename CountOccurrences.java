import java.util.Scanner;

public class CountOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter number to count: ");
        int target = sc.nextInt();
        int count = 0;

        for (int value : arr) {
            if (value == target) {
                count++;
            }
        }

        System.out.println(target + " appears " + count + " time(s).");
        sc.close();
    }
}
