class Solution {
    public int findTheWinner(int n, int k) {      
        Deque<Integer> deque = new ArrayDeque<>();
        Stack<Integer> stack = new Stack<>();
        for (int i = 1; i <= n; i++) {
            deque.addLast(i);
        }
        int count = 0;
        while (deque.size() + stack.size() > 1) {
            int person = deque.removeFirst();
            count++;
            if (count == k) {
                count = 0;
            } else {
                stack.push(person);
            }
            if (deque.isEmpty()) {
                while (!stack.isEmpty()) {
                    deque.addFirst(stack.pop());
                }
            }
        }
        if (!deque.isEmpty()) {
            return deque.peekFirst();
        }
        return stack.peek();
    }
}