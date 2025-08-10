
import java.util.*;

public class Q_170_SlidingWindowMaximum {
    public static void main(String[] args) {
        int[] arr = { 1, 3, -1, -3, 5, 3, 6, 7 };
        int k = 3;
        List<Integer> result = new ArrayList<>();
        Deque<Integer> deQue = new ArrayDeque<>();

        for (int i = 0; i < arr.length; i++) {
            if (!deQue.isEmpty() && deQue.peekFirst() <= i - k) {
                deQue.pollFirst();
            }

            while (!deQue.isEmpty() && arr[deQue.peekLast()] < arr[i]) {
                deQue.pollLast();
            }

            deQue.offerLast(i);

            if (i >= k - 1) {
                result.add(arr[deQue.peekFirst()]);
            }
        }

        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
