package Dec2026.DSA;

import java.util.Scanner;

public class ValidNaming {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.hasNextLine() ? sc.nextLine() : "";
        System.out.println(name.matches("[a-zA-Z_][a-zA-Z0-9_]*"));
        sc.close();
    }
}
