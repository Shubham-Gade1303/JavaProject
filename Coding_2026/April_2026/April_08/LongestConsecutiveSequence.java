import java.util.HashSet;

public class LongestConsecutiveSequence {
    static int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;
        for (int num : set) {
            if (num != Integer.MIN_VALUE && set.contains(num - 1)) {
                continue;
            }
            int current = num;
            int count = 1;
            while (current != Integer.MAX_VALUE && set.contains(current + 1)) {
                current++;
                count++;
            }
            longest = Math.max(count, longest);
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 2, 1, 3};
        System.out.println(longestConsecutive(nums));
    }
}
