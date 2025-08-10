
import java.util.Scanner;

public class Q_260_RemoveLeadingZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String result = str.replaceFirst("^0+", "");
        System.out.println(result);
    }
}
