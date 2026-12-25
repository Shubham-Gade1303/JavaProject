package Dec2026.BasicCoding;

import java.util.Scanner;

public class wordCount{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        String[] word = s.split(" ");

        int count = word[word.length-1].length();
        System.out.println(count);
    }
}