class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int max=-1;
        int smax=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(s.charAt(i)>='a' && s.charAt(i)<='z') continue;
            int num=s.charAt(i)-'0';
            if(max<num){
                smax=max;
                max=num;
                
            } else if (num < max && num > smax) {
                smax = num;
            }
        }
    return smax==Integer.MIN_VALUE?-1:smax;
    }
}