
import java.util.Scanner;

class Q_003_SQuare {

    int number;

    void acceptNumber() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        number = sc.nextInt();
    }

    void showSQuare() {
        int sQuare = number * number;
        System.out.println("SQuare of " + number + " is: " + sQuare);
    }

    public static void main(String[] args) {
        Q_003_SQuare obj = new Q_003_SQuare();
        obj.acceptNumber();
        obj.showSQuare();
    }
}
