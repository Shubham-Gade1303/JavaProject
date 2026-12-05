package Dec2026.DSA;

import java.util.Scanner;

public class ResultStringAfterAdjecunt {
    public String resultAdjecunt(String s){
        StringBuilder sb = new StringBuilder();

        for(char ch : s.toCharArray()){
            if(sb.length()>0){

                char last =sb.charAt(sb.length()-1);
                int diff = Math.abs(ch - last);

                if(diff ==1 || diff ==25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }

            }
            sb.append(ch);
        }


        return sb.toString();
    }
    

    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        System.out.print("Enter String: ");
        String s = sc.next();

        ResultStringAfterAdjecunt obj = new ResultStringAfterAdjecunt();
        String result = obj.resultAdjecunt(s);
        System.out.print("result : "+ result);


    }
}
