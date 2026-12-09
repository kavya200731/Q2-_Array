import java.util.Scanner;

public class FindDuplicateElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Duplicate elements: ");
        boolean found = false;
        for (int i = 0; i < n; i++) {
            boolean appearedBefore = false;
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    appearedBefore = true;
                    break;
                }
            }

            if (!appearedBefore) {
                for (int j = i + 1; j < n; j++) {
                    if (arr[i] == arr[j]) {
                        System.out.print(arr[i] + " ");
                        found = true;
                        break;
                    }
                }
            }
        }

        if (!found) {
            System.out.print("None");
        }
        System.out.println();
        sc.close();
    }
}
