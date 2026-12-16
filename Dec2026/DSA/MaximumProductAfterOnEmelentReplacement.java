package Dec2026.DSA;

import java.util.Arrays;
import java.util.Scanner;
// leetcode problem statement for this 
//You are given an integer array nums.      
// You must replace exactly one element in the array with any integer value in the range [-105, 105] (inclusive).
// After performing this single replacement, determine the maximum possible product of any three elements at distinct indices from the modified array.
// Return an integer denoting the maximum product achievable.
// Example 1:
// Input: nums = [-5,7,0]
// Output: 3500000
// Explanation:

// Replacing 0 with -105 gives the array [-5, 7, -105], which has a product (-5) * 7 * (-105) = 3500000. The maximum product is 3500000.

public class MaximumProductAfterOnEmelentReplacement {

    public long maxProduct(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;
        long x = 100000L;

        long a = nums[0];
        long b = nums[1];
        long c = nums[n - 2];
        long d = nums[n - 1];

       return Math.max(
            Math.max(a * b * x, c * d * x),
            -a * d * x
        );
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size: ");
        int size = sc.nextInt();

        int[] nums = new int[size];

        System.out.println("Enter Elements:");

        for (int i = 0; i < size; i++) {
            nums[i] = sc.nextInt();
        }

        MaximumProductAfterOnEmelentReplacement obj =
                new MaximumProductAfterOnEmelentReplacement();

        long result = obj.maxProduct(nums);

        System.out.println("Maximum Product: " + result);

        sc.close();
    }
}