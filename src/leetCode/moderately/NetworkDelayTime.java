package leetCode.moderately;

import java.util.*;

/**
 * @author: gj
 * @description: 743. 网络延迟时间
 */
public class NetworkDelayTime {

    public int networkDelayTime(int[][] times, int n, int k) {
        // key = 当前节点， value[0]表示目标节点， value[1]表示从当前节点到目标节点的花费
        Map<Integer, List<int[]>> map = new HashMap<>();
        for (int[] time : times) {
            int cur = time[0];
            int tar = time[1];
            int cost = time[2];
            List<int[]> list = map.getOrDefault(cur, new ArrayList<>());
            list.add(new int[]{tar, cost});
            map.put(cur, list);
        }
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{k, 0});
        while (!pq.isEmpty()) {
            int[] poll = pq.poll();
            int curNode = poll[0];
            int cost = poll[1];
            // 如果队列内的值比当前节点已知最小值还大，说明这是某一次非最优解的节点松弛得到的节点，
            // 没有在队列内实时更新去除，属于无效数据了，可以直接跳过
            if (cost > dist[curNode]) {
                continue;
            }
            // 当前节点没有出度，无需松弛
            if (!map.containsKey(curNode)) {
                continue;
            }
            // 使用当前节点松弛其他节点
            for (int[] ints : map.get(curNode)) {
                int tar = ints[0];
                int newCost = ints[1] + cost;
                if (newCost < dist[tar]) {
                    dist[tar] = newCost;
                    pq.offer(new int[]{tar, newCost});
                }
            }
        }
        int max = 0;
        for (int i = 1; i < dist.length; i++) {
            int d = dist[i];
            if (d == Integer.MAX_VALUE) {
                return -1;
            }
            max = Math.max(max, d);
        }
        return max;
    }
}
