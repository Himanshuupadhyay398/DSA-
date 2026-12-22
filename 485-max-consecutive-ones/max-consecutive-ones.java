class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int j=0;
        int maxCount=0;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                maxCount=Math.max(maxCount,i-j+1);
            }else{
                j=i+1;
            }
        }
    return maxCount;
    }
}