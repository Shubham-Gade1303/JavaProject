package Dec2026.DSA;
import java.util.*;
public class CanMakeSubsequence {

    public boolean canMakeSubsequence(String str1, String str2) {
        int targetIndex = 0;

        for (int i = 0; i < str1.length() && targetIndex < str2.length(); i++) {
            char current = str1.charAt(i);
            char next = current == 'z' ? 'a' : (char) (current + 1);

            if (str2.charAt(targetIndex) == current
                    || str2.charAt(targetIndex) == next) {
                targetIndex++;
            }
        }

        return targetIndex == str2.length();
    }

    public static void main(String[] args) {

        CanMakeSubsequence sol = new CanMakeSubsequence();

        String[][] tests = {
            {"abc", "abc"},
            {"abc", "axc"},
            {"abc", "ab"},
            {"abc", "abcd"},
            {"abc", "xbc"},
            {"abc", "abx"},
            {"a", "b"},
            {"a", "a"},
            {"abc", "xyz"},
            {"aaa", "bbb"},
            {"ace", "abcde"},
            {"abcd", "acbd"},
            {"abcd", "adcb"},
            {"ab", "a"},
            {"abcd", "abc"}
        };

        boolean[] expected = {
            true, false, true, false, false,
            false, true, true, false, true,
            false, false, false, true, true
        };

        for (int i = 0; i < tests.length; i++) {

            boolean actual = sol.canMakeSubsequence(
                tests[i][0], tests[i][1]
            );

            System.out.println(
                "Test " + (i + 1) +
                " | Expected: " + expected[i] +
                " | Actual: " + actual +
                " | " + (actual == expected[i] ? "PASS" : "FAIL")
            );
        }
    }
}
