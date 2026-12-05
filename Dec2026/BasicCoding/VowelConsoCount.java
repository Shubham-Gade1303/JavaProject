package Dec2026.BasicCoding;

public class VowelConsoCount {
    public static void main(String[] args) {
        String s = "hello world";
        int vowel =0;
        int conso =0;

for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);

        if(ch >= 'a' && ch <='z'){
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vowel++;
            }
            else{
                conso++;
            }
        }

    }

    System.out.println("Vowel: "+ vowel);
    System.out.println("Conso: "+ conso);

    }
}
