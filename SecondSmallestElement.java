import java.util.Scanner;

public class SecondSmallestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Integer smallest = null;
        Integer secondSmallest = null;

        for (int value : arr) {
            if (smallest == null || value < smallest) {
                if (smallest == null || value != smallest) {
                    secondSmallest = smallest;
                    smallest = value;
                }
            } else if (value > smallest && (secondSmallest == null || value < secondSmallest)) {
                secondSmallest = value;
            }
        }

        if (secondSmallest == null) {
            System.out.println("No second-smallest distinct element.");
        } else {
            System.out.println("Second-smallest distinct element: " + secondSmallest);
        }

        sc.close();
    }
}
