class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int j = 0;
        int maxCount = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                maxCount++;
            } else {
                max = Math.max(max, maxCount);
                maxCount = 0;
            }
        }
        max = Math.max(max, maxCount);
        return max;
    }
}