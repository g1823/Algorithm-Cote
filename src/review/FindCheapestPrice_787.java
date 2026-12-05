package review;

import java.util.Arrays;

/**
 * @author: gj
 * @description: 787. K 站中转内最便宜的航班_复习
 */
public class FindCheapestPrice_787 {

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        // k 站中转 = 最多 k + 1 条边；dist 的初始状态代表"0 条边"，所以跑 k + 1 轮
        for (int i = 0; i <= k; i++) {
            // 读旧 dist、写新 next：本轮只能基于上一轮的结果扩展，一次只多走一条边
            int[] next = dist.clone();
            for (int[] flight : flights) {
                int f = flight[0];
                int t = flight[1];
                int c = flight[2];
                if (dist[f] == Integer.MAX_VALUE || dist[f] + c >= next[t]) {
                    continue;
                }
                next[t] = dist[f] + c;
            }
            dist = next;
        }
        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}
