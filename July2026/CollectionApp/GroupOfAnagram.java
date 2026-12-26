package July2026.CollectionApp;

import java.util.*;

public class GroupOfAnagram {
    public List<List<String>> groupAnagramList(String[] s){
        Map<String, List<String>> map = new LinkedHashMap<>();

        for(String word : s){
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter Size: ");
        int size = sc.nextInt();

        String[] s = new String[size];
        for(int i = 0; i < size; i++){
            s[i] = sc.next();
        }

        System.out.println(new GroupOfAnagram().groupAnagramList(s));
    }
}
