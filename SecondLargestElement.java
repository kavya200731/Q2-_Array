import java.util.Scanner;

public class SecondLargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Integer largest = null;
        Integer secondLargest = null;

        for (int value : arr) {
            if (largest == null || value > largest) {
                if (largest == null || value != largest) {
                    secondLargest = largest;
                    largest = value;
                }
            } else if (value < largest && (secondLargest == null || value > secondLargest)) {
                secondLargest = value;
            }
        }

        if (secondLargest == null) {
            System.out.println("No second-largest distinct element.");
        } else {
            System.out.println("Second-largest distinct element: " + secondLargest);
        }

        sc.close();
    }
}
