
import java.util.Scanner;

public class Q_049_DigitFrequency {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int[] freQ = new int[10]; 

        int temp = number;
        while (temp > 0) {
            int digit = temp % 10;
            freQ[digit]++;
            temp /= 10;
        }

        System.out.println("Digit freQuencies in number " + number + ":");
        for (int i = 0; i < 10; i++) {
            if (freQ[i] > 0) {
                System.out.println("Digit " + i + ": " + freQ[i] + " time(s)");
            }
        }
    }
}
