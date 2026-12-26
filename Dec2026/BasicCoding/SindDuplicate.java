package Dec2026.BasicCoding;

public class SindDuplicate {
    public static void main(String[] args) {
        printDuplicates("programming");
    }

    static void printDuplicates(String s) {
        for(int i=0;i<s.length();i++){
            if (s.indexOf(s.charAt(i)) != i) {
                continue;
            }
            int count =1;

            for(int j=i+1;j<s.length();j++){
                if(s.charAt(i) == s.charAt(j)){
                    count++;
                }
            }
            if( count >1){
                System.out.println(s.charAt(i) +" = "+ count);
            }
        }
    }
}
