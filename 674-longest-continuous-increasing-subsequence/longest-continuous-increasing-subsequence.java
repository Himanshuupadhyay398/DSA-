class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int n=nums.length;
        int count=1;
        int max=1;
        for(int i=1;i<n;i++){
            if(nums[i]>nums[i-1]){
                count++;
            }else{
                max=Math.max(max,count);
                count=1;
            }
        }
            max=Math.max(count,max); 
    return max;
    }
}