class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int remain = n - 1;
        int prefix[] = new int[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }
        int fix[] = new int[n];
        for (int i = 0; i < n; i++) {
            int nextsum = prefix[n - 1] - prefix[i];

            int forward = nextsum - nums[i] * (n - i - 1);

            int leftsum = (i == 0) ? 0 : prefix[i - 1];

            int prev = nums[i] * i - leftsum;

            fix[i] = prev + forward;
        }
        return fix;
    }
}