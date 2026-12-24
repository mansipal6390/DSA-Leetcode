import java.util.*;

class Solution {
    public int longestBalanced(String s) {
        int n = s.length();
        int zeros = 0, ones = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '0') zeros++;
            else ones++;
        }

        int limit = 2 * Math.min(zeros, ones);

        if (limit == 0) return 0;

        Map<Integer, ArrayDeque<Integer>> map = new HashMap<>();

        map.computeIfAbsent(0, k -> new ArrayDeque<>()).add(0);

        int sum = 0;
        int ans = 0;

        for (int i = 1; i <= n; i++) {

            sum += s.charAt(i - 1) == '1' ? 1 : -1;

            for (int diff = -2; diff <= 2; diff += 2) {

                ArrayDeque<Integer> q = map.get(sum + diff);

                if (q == null) continue;

                while (!q.isEmpty() && i - q.peekFirst() > limit) {
                    q.pollFirst();
                }

                if (!q.isEmpty()) {
                    ans = Math.max(ans, i - q.peekFirst());
                }
            }

            map.computeIfAbsent(sum, k -> new ArrayDeque<>())
               .addLast(i);
        }

        return ans;
    }
}