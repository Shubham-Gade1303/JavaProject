package Dec2026.DSA;

public class LongestNonDecreasingSubArray {

    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int prevRun = 0;
        int run = 1;
        int kept = 1;
        int ans = 1;

        for (int i = 1; i < n; i++) {

            // Replace the current element
            ans = Math.max(ans, run + 1);

            boolean ordered = nums[i - 1] <= nums[i];

            // Keep the current element unchanged
            if (ordered) {
                kept++;
            } else {
                kept = 2;
            }

            // Replace the previous element
            if (i >= 2 && nums[i - 2] <= nums[i]) {
                kept = Math.max(kept, prevRun + 2);
            }

            ans = Math.max(ans, kept);

            prevRun = run;

            if (ordered) {
                run++;
            } else {
                run = 1;
            }
        }

        return ans;
    
}




public static void main(String[] args) {
    LongestNonDecreasingSubArray obj = new LongestNonDecreasingSubArray();

    int[] nums = {1, 2, 3, 1, 2};

    int result = obj.longestSubarray(nums);

    System.out.println("Longest Subarray Length: " + result);
}
}
