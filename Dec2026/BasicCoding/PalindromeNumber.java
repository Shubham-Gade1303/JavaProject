package Dec2026.BasicCoding;

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int org = num;
        int rev =0;

        while(num >0){
            int digit = num % 10;
            rev = rev *10 +digit;
            num = num /10;
        }
        System.out.println(org == rev ? " palindrome " : " not palindrome");
    }
}
