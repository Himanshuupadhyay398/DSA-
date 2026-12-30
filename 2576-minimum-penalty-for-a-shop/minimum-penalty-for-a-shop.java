class Solution {
    public int bestClosingTime(String s) {
        int n=s.length();
        int county=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='Y'){
                county++;
            }
        }
        int countn=0;
        int penalty=county;
        int total=0;
        int hour=0;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(county+countn < penalty){
                penalty=county+countn;
                hour=i;
            }
            if(ch=='Y'){
                county--;
            }else if(ch=='N'){
                countn++;
            }

        }
        if(county+countn < penalty){
            penalty=county+countn;
            hour=n;
        }
    return hour;
    }
}