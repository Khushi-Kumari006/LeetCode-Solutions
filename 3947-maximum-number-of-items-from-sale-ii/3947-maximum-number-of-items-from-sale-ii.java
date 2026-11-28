class Solution {
    private static class Item {
        public final double price;
        public final int count;
        public Item(double price, int count) {
            this.price = price;
            this.count = count;
        }

        public String toString() {
            return "price: " + price + " count: " + count;
        }
    }
    public int maximumSaleItems(int[][] items, int budget) {
        Map<Integer, Integer> factorCountMap = new HashMap<>();
        int maxFactor = 0;
        int minPrice = Integer.MAX_VALUE;
        for (int[] item: items) {
            int factor = item[0];
            int price = item[1];
            factorCountMap.put(factor, factorCountMap.getOrDefault(factor, 0) + 1);
            maxFactor = Math.max(maxFactor, factor);
            minPrice = Math.min(minPrice, price);
        }
        Map<Integer, Integer> copyMap = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry: factorCountMap.entrySet()) {
            int initialFactor = entry.getKey();
            int factor = initialFactor;
            int count = factorCountMap.getOrDefault(factor, 0);
            if (count > 0) --count;
            factor += initialFactor;
            while (factor <= maxFactor) {
                count += factorCountMap.getOrDefault(factor, 0);
                factor += initialFactor;
            }
            copyMap.put(initialFactor, count);
        }
        Queue<Item> q = new PriorityQueue<>((a,b) -> {
                if (a.price == b.price) return b.count - a.count;
                else return Double.compare(a.price, b.price);
        });
        for (int[] item: items) {
            int factor = item[0];
            int price = item[1];
            int copies = copyMap.getOrDefault(factor, 0);
            if (copies > 0) {
                double realPrice = price / 2.0;
                Item newItem = new Item(realPrice, copies * 2);
                q.add(newItem);
            }
            Item newItem = new Item(price, budget / price);
            q.add(newItem);
        }
        int resPrice = 0;
        int res = 0;
        while (!q.isEmpty()) {
            Item curItem = q.poll();
            if (resPrice + curItem.count * curItem.price <= budget) {
                resPrice += curItem.count * curItem.price;
                res += curItem.count;
            } else {
                int diff = budget - resPrice;
                int addCount = diff / ((int)(2 * curItem.price));
                res += 2 * addCount;
                resPrice += 2 * addCount * curItem.price;
            }
        }
        res += (budget - resPrice) / minPrice;
        return res;
    }
}