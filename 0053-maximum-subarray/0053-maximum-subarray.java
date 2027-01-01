//DP approach
//Define:
//dp[i] = Maximum sum of a subarray ending exactly at index i.
//We have two choices:
//1. Start a new subarray from the current element.
//2. Extend the previous subarray by adding the current element.
class Solution {
    public int maxSubArray(int[] nums) {

        int n = nums.length;

        if (n == 0) {
            return 0;
        }

        int[] dp = new int[n];

        dp[0] = nums[0];

        int maxi = dp[0];

        for (int i = 1; i < n; i++) {

            dp[i] = Math.max(
                nums[i],
                nums[i] + dp[i - 1]
            );

            maxi = Math.max(maxi, dp[i]);
        }

        return maxi;
    }
}
