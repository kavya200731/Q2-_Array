import java.util.Scanner;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int nextPosition = 0;
        for (int value : arr) {
            if (value != 0) {
                arr[nextPosition] = value;
                nextPosition++;
            }
        }
        while (nextPosition < n) {
            arr[nextPosition] = 0;
            nextPosition++;
        }

        System.out.print("Array after moving zeros: ");
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
        sc.close();
    }
}
