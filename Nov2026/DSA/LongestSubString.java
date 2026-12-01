package Nov2026.DSA;

import java.util.HashMap;
import java.util.Map;

public class LongestSubString {
    public int longApp(String s){

        Map<Character, Integer> map = new HashMap<>();
            int left =0;
            int maxLen =0;

            for(int i=0 ; i<s.length();i++){
                char c = s.charAt(i);
                if(map.containsKey(c) && map.get(c) >= left){
                    left = map.get(c)+1;
                }

                map.put(c, i);
                maxLen = Math.max(maxLen, i-left+1);
            }


        return maxLen;
    }
    


    public static void main(String[] args) {
        String s = "abcdaabbcc";

        LongestSubString obj = new LongestSubString();
        int result = obj.longApp(s);

        System.out.println(result+" ");
    }
}
