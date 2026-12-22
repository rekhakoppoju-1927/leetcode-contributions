class Solution {
    public int thirdMax(int[] nums) {
        long firstmax = Long.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>firstmax){
                firstmax = nums[i];
            }
        }
        long secondmax = Long.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < firstmax && nums[i] > secondmax) {
                secondmax = nums[i];
            }
        }
        long thirdmax = Long.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < secondmax && nums[i] > thirdmax) {
                thirdmax = nums[i];
            }
        }
        if (thirdmax == Long.MIN_VALUE) {
            return (int) firstmax;
        }
        return (int) thirdmax;
    }
}