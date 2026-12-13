package Dec2026.DSA;

import java.util.Arrays;
import java.util.Scanner;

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