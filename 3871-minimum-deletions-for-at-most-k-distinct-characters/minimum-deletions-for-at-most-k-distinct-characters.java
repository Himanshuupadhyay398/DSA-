class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        int freq[]=new int[26];

        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        
        Arrays.sort(freq);
        int count=0;
        for(int i=freq.length-1;i>=freq.length-k;i--){
            count+=freq[i];
        }
    return n-count;
    }
}