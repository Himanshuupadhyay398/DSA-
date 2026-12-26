class Solution {
    public int numPairsDivisibleBy60(int[] time) {
        int n = time.length;
        int freq[] = new int[60];
        int count = 0;
        for (int i : time) {

            int rem = i % 60;
            int target = (60 - rem) % 60;

            count += freq[target];
            freq[rem]++;
        }
        return count;
    }
}