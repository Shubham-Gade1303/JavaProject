package Dec2026.DSA;

import java.util.HashMap;

public class KthDistinctStringinanArray {

    public String KthDist(String[] arr, int k){

        HashMap<String, Integer> freq = new HashMap<>();
        for(String str : arr){
            freq.put(str, freq.getOrDefault(str,0)+1);
        }

        for(String str :arr){
            if(freq.get(str) ==1){
                k--;
                if(k==0){
                    return str;
                }
            }
        }

        return "";
    }


    public static void main(String[] args) {
        String[] arr = {"d", "b", "c", "b", "c", "a"};
        int k =2;

        KthDistinctStringinanArray Obj = new KthDistinctStringinanArray();

        String result = Obj.KthDist(arr, k);

        System.out.println( "Result " + result);

    }
    
}
