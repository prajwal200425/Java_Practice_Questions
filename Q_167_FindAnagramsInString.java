
import java.util.ArrayList;
import java.util.List;

public class Q_167_FindAnagramsInString {
    public static void main(String[] args) {
        String str = "cbaebabacd";
        String pattern = "abc";
        List<Integer> result = new ArrayList<>();

        int[] patternFreQ = new int[26];
        int[] windowFreQ = new int[26];
        int k = pattern.length();

        for (int i = 0; i < k; i++) {
            patternFreQ[pattern.charAt(i) - 'a']++;
            windowFreQ[str.charAt(i) - 'a']++;
        }

        if (matches(patternFreQ, windowFreQ)) {
            result.add(0);
        }

        for (int i = k; i < str.length(); i++) {
            windowFreQ[str.charAt(i) - 'a']++;
            windowFreQ[str.charAt(i - k) - 'a']--;

            if (matches(patternFreQ, windowFreQ)) {
                result.add(i - k + 1);
            }
        }

        System.out.println(result);
    }

    static boolean matches(int[] a, int[] b) {
        for (int i = 0; i < 26; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
}
