import java.util.Scanner;

public class FindCommonElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int firstSize = sc.nextInt();
        int[] first = new int[firstSize];
        System.out.println("Enter first array elements:");
        for (int i = 0; i < firstSize; i++) {
            first[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int secondSize = sc.nextInt();
        int[] second = new int[secondSize];
        System.out.println("Enter second array elements:");
        for (int i = 0; i < secondSize; i++) {
            second[i] = sc.nextInt();
        }

        System.out.print("Common elements: ");
        boolean found = false;
        for (int i = 0; i < firstSize; i++) {
            boolean appearedBefore = false;
            for (int j = 0; j < i; j++) {
                if (first[i] == first[j]) {
                    appearedBefore = true;
                    break;
                }
            }

            if (!appearedBefore) {
                for (int value : second) {
                    if (first[i] == value) {
                        System.out.print(first[i] + " ");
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
