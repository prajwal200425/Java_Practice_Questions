
import java.util.Scanner;

public class Q_055_ArrayElementFrequency {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[10];
        int[] freQ = new int[10];

        System.out.println("Enter 10 elements:");
        for (int i = 0; i < 10; i++) {
            arr[i] = scanner.nextInt();
            freQ[i] = -1;
        }

        for (int i = 0; i < 10; i++) {
            if (freQ[i] == -1) {
                int count = 1;
                for (int j = i + 1; j < 10; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                        freQ[j] = 0;
                    }
                }
                freQ[i] = count;
            }
        }

        System.out.println("Element freQuencies:");
        for (int i = 0; i < 10; i++) {
            if (freQ[i] != 0) {
                System.out.println(arr[i] + " => " + freQ[i]);
            }
        }
    }
}
