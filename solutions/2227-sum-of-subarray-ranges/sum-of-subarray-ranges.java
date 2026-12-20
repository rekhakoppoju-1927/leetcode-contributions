class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long maxSum = 0;
        long minSum = 0;

        for (int i = 0; i < n; i++) {

            int leftMax = i + 1;
            int rightMax = n - i;

            int leftMin = i + 1;
            int rightMin = n - i;

            for (int j = i - 1; j >= 0; j--) {
                if (nums[j] > nums[i]) {
                    leftMax = i - j;
                    break;
                }
            }

            for (int j = i + 1; j < n; j++) {
                if (nums[j] >= nums[i]) {
                    rightMax = j - i;
                    break;
                }
            }

            for (int j = i - 1; j >= 0; j--) {
                if (nums[j] < nums[i]) {
                    leftMin = i - j;
                    break;
                }
            }

            for (int j = i + 1; j < n; j++) {
                if (nums[j] <= nums[i]) {
                    rightMin = j - i;
                    break;
                }
            }

            maxSum += (long) nums[i] * leftMax * rightMax;
            minSum += (long) nums[i] * leftMin * rightMin;
        }

        return maxSum - minSum;
    }
}