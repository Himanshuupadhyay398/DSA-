class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int total = 0, prefix = 0;
        int[] ans = new int[n];

        for (int x : nums) {
            total += x;
        }

        for (int i = 0; i < n; i++) {

            int left = nums[i] * i - prefix;

            prefix += nums[i];

            int right = total - prefix
                        - nums[i] * (n-i-1);

            ans[i] = left + right;
        }

        return ans;
    }
}