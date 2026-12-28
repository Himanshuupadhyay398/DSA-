class Solution {
    public int maxScore(String s) {
        int n=s.length();
        int count0=0;
        int count1=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='1') count1++;
        }
        int max=0;
        for(int i=0;i<n-1;i++){
            char ch=s.charAt(i);
            if(ch=='0'){
                count0++;
            }else{
                count1--;
            }
            max=Math.max(max,count0+count1);
        }
        // max=Math.max(max,count0+count1);
    return max;
    }
}