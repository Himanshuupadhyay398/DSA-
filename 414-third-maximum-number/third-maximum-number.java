class Solution {
    public int thirdMax(int[] nums) {
        int n=nums.length;

        long max = Long.MIN_VALUE;
        long smax = Long.MIN_VALUE;
        long tmax = Long.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(nums[i]>max){
                tmax=smax;
                smax=max;
                max=nums[i];
            }else if(nums[i]<max && nums[i]>smax){ 
                tmax=smax;
                smax=nums[i];
            }else if(nums[i]<smax && nums[i]>tmax) tmax=nums[i];
        }
    return tmax==Long.MIN_VALUE?(int)max:(int)tmax;
    }
}