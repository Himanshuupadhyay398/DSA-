class Solution {
    public int maxOperations(int[] nums, int k) {
        int n=nums.length;
        int count=0;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        for(int i:nums){
            if(map.get(i)==0) continue;
            map.put(i,map.get(i)-1);
            if(map.getOrDefault(k-i,0)>0){
                map.put(k-i,map.get(k-i)-1);
                count++;
            }
        }
    return count;
    }
}