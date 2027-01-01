// Kadane's Algorithm is one of the most important array algorithms for DSA interviews. It's especially important for solving the Maximum Subarray Sum problem.
class Solution {
    public int maxSubArray(int[] nums) {

        int sum = 0;
        int maxi = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {

            sum += nums[i];

            maxi = Math.max(maxi, sum);

            if (sum < 0) {
                sum = 0;
            }
        }

        return maxi;
    }
}
