class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        int i = 0;
        int j = 0;
        int replaced = 0;
        if(m>n){
            return false;
        }
        while(i<m && j<n){
            if(s.charAt(i) == t.charAt(j)){
                i++;
                j++;
            }
            else if(i+1<m && j+1<n && s.charAt(i+1) == t.charAt(j+1) && replaced<1){
                replaced++;
                i++;
                j++;
            }
            else if(j+1<n && s.charAt(i) == t.charAt(j+1) && (m-i<n-j)){
                j++;
            }
            else if(m-i<n-j){
                j++;
            }
            else if(replaced<1){
                replaced ++;
                i++;
                j++;
            }
            else{
                return false;
            }
        }
        return true;
    }
}