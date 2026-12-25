package Dec2026.DSA;

import java.util.Scanner;

public class ValidNaming {
    public static void main(String[] args) {
        Scanner sc =   new Scanner(System.in);
        
        String s = sc.next();

            boolean valid = true;

            for(int i=0;i<s.length();i++){
                char ch = s.charAt(i);



                
            if (i == 0) {
                if (!((ch >= 'a' && ch <= 'z') ||
                      (ch >= 'A' && ch <= 'Z') ||
                      ch == '_')) {
                    valid = false;
                    break;
                }
            } else {
                if (!((ch >= 'a' && ch <= 'z') ||
                      (ch >= 'A' && ch <= 'Z') ||
                      (ch >= '0' && ch <= '9') ||
                      ch == '_')) {
                    valid = false;
                    break;
            }
         }
        }
        System.out.print(valid);
    }
}
