package Dec2026.BasicCoding;

public class CheckPalindrome {
    public static void main(String[] args) {
        String s = "madam";
        String rev = "";

        for(int i=s.length()-1;i>=0;i--){
            rev = rev + s.charAt(i);
        }

        if(rev.equals(s)){
            System.out.println("String is Palindrome");
        }else{
            System.out.print("Not Palindrome");
        }
    }
}
