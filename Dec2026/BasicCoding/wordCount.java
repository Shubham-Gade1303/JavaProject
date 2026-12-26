package Dec2026.BasicCoding;

import java.util.Scanner;

public class wordCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.hasNextLine() ? sc.nextLine() : "";
        System.out.println(lengthOfLastWord(line));
        sc.close();
    }

    static int lengthOfLastWord(String line) {
        int end = line.length();
        while (end > 0 && Character.isWhitespace(line.charAt(end - 1))) {
            end--;
        }
        int start = end;
        while (start > 0 && !Character.isWhitespace(line.charAt(start - 1))) {
            start--;
        }
        return end - start;
    }
}
