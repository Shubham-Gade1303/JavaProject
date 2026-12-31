package Dec2026.DSA;

public class ReverseVowelsofaString {

    
    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            if (!isVowel(arr[left])) {
                left++;
            }
            else if (!isVowel(arr[right])) {
                right--;
            }
            else {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        return new String(arr);
    }

    private boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' ||
               ch == 'i' || ch == 'o' ||
               ch == 'u' || ch == 'A' ||
               ch == 'E' || ch == 'I' ||
               ch == 'O' || ch == 'U';
    
}



    public static void main(String[] args) {
        String s = "IceCreAm";

        ReverseVowelsofaString obj = new ReverseVowelsofaString();
        String result  = obj.reverseVowels(s);

        System.out.print(result);


    }
    
}
