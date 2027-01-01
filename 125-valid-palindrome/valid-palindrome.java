class Solution {
    public boolean isPalindrome(String s) {
        s=s.trim();
        int n=s.length();
        int i=0,j=n-1;
        while(i<j){
            char ch=s.charAt(i);
            char ch1=s.charAt(j);
            if(!Character.isLetterOrDigit(ch)){
                i++;
            }else if(!Character.isLetterOrDigit(ch1)){
                j--;
            }else if(Character.toLowerCase(ch)!=Character.toLowerCase(ch1)){
                return false;
            }else{

                i++;
                j--;
            }

        }
    return true;
    }
}