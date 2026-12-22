class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> height = new HashMap<>();
        Map<Integer, Integer> rows = new HashMap<>();
        int ans = 0;
        for (char c : s.toCharArray()) {
            int level = height.getOrDefault(c, 0);
            rows.put(level, rows.getOrDefault(level, 0) + 1);
            if (rows.get(level) > k) {
                ans++;
            }
            height.put(c, level + 1);
        }
        return ans;
    }
}