package Dec2026.BasicCoding;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordPattern{

    public  boolean wordPattern(String pattern, String s){

        String[] word = s.split(" ");
        if(pattern.length() != word.length){
            return  false;
        }

        Map<String, Character> wordToChar = new HashMap<>();
        Map<Character, String> chartoWord = new HashMap<>();

        for(int i =0;i<pattern.length();i++){
            char ch = pattern.charAt(i);
            String words =  word[i];

            if(chartoWord.containsKey(ch) && !chartoWord.get(ch).equals(words)) return false;

            if(wordToChar.containsKey(words) && !wordToChar.get(words).equals(ch)) return false;
            
            chartoWord.put(ch, words);
            wordToChar.put(words, ch);


        }
        return true;


    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("String Pattern: ");
        String pattern = sc.nextLine();

        System.out.print("String: ");
        String s = sc.nextLine();

        WordPattern obj = new WordPattern();

        boolean result = obj.wordPattern(pattern, s);
        System.out.println("Result : " + result);


   }
}
