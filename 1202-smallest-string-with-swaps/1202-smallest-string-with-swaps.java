class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        for (List<Integer> pair : pairs) {
            dsu.union(pair.get(0), pair.get(1));
        }
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(dsu.find(i), k -> new ArrayList<>()).add(i);
        }
        char[] chars = s.toCharArray();
        for (List<Integer> indices : groups.values()) {
            int[] count = new int[26];
            for (int index : indices) {
                count[chars[index] - 'a']++;
            }
            int pos = 0;
            for (int c = 0; c < 26; c++) {
                while (count[c]-- > 0) {
                    chars[indices.get(pos++)] = (char) ('a' + c);
                }
            }
        }
        return new String(chars);
    }
    private static class DSU {
        private final int[] parent;
        private final int[] size;
        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        void union(int a, int b) {
            a = find(a);
            b = find(b);

            if (a == b) {
                return;
            }
            if (size[a] < size[b]) {
                int temp = a;
                a = b;
                b = temp;
            }
            parent[b] = a;
            size[a] += size[b];
        }
    }
}