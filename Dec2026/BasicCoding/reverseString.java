package Dec2026.BasicCoding;

public class reverseString {
    public String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static void main(String[] args) {
        String s = "String";
        System.out.println(new reverseString().reverse(s));
    }
}
