class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();

        int prefix=0;
        map.put(0,-1);
        for(int i=0;i<n;i++){
            prefix+=nums[i];

            int rem=((prefix%k)+k)%k;
            if(map.containsKey(rem)){
                if(i-map.get(rem)>1){
                    return true;
                }
            }

            map.putIfAbsent(rem,i);
        }
    return false;
    }
}