class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder st=new StringBuilder();
        st.append(s.charAt(0));
        for(int i=1;i<n;i++){
            if(i%2!=0)
                st.append((char)(s.charAt(i-1)+s.charAt(i)-'0'));
            else
                st.append(s.charAt(i));
        }
    return st.toString();
    }
}