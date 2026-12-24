class Solution {
    public int bulbSwitch(int n) {
        if(n <= 1) return n; 
        int cnt = 1; 
        for(int i = 2; i * i <= n; i++) {
            cnt++; 
        }
        return cnt; 
    }
}