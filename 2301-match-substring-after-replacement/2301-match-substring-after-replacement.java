class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        boolean[][] val = new boolean[128][128];
        for (int i = 0; i < mappings.length; i++) {
            int old = mappings[i][0];
            int newW = mappings[i][1];
            val[old][newW] = true;
        }
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char a = s.charAt(i + j);
                char b = sub.charAt(j);
                if (a == b) continue;
                boolean possible = false;
                if (val[b][a]) {
                    possible = true;
                }
                if (!possible) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
        }
        return false;
    }
}