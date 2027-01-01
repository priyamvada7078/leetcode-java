//we'll modify the algorithm to also return which elements form that maximum-sum subarray.

class Solution {
    public int maxSubArray(int[] nums) {

        int sum = 0;
        int maxi = Integer.MIN_VALUE;

        int start = 0;
        int ansStart = -1;
        int ansEnd = -1;

        for (int i = 0; i < nums.length; i++) {

            if (sum == 0) {
                start = i;
            }

            sum += nums[i];

            if (sum > maxi) {
                maxi = sum;
                ansStart = start;
                ansEnd = i;
            }

            if (sum < 0) {
                sum = 0;
            }
        }

        System.out.println("Maximum Sum: " + maxi);

        System.out.print("Subarray: ");

        for (int i = ansStart; i <= ansEnd; i++) {
            System.out.print(nums[i] + " ");
        }

        return maxi;
    }
}
