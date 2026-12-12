package review;

import java.util.HashMap;
import java.util.Map;

/**
 * @author: gj
 * @description: 128. 最长连续序列_复习
 */
public class LongestConsecutive_128 {

    /**
     * 并查集解法
     */
    public int longestConsecutive(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = 0;
        for (int num : nums) {
            if (!map.containsKey(num)) {
                map.put(num, n++);
            }
        }
        int[] parents = new int[n];
        int[] rank = new int[n];
        // 存储每个元素为根时连续数量
        int[] r = new int[n];
        for (int i = 0; i < n; i++) {
            parents[i] = i;
            r[i] = 1;
        }
        map.forEach((key, value) -> {
            if (map.containsKey(key + 1)) {
                int f = value;
                int t = map.get(key + 1);
                union(f, t, parents, rank, r);
            }
        });
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (i == parents[i]) {
                max = Math.max(max, r[i]);
            }
        }
        return max;
    }

    private void union(int f, int t, int[] parents, int[] rank, int[] r) {
        int rootF = find(f, parents);
        int rootT = find(t, parents);
        // 不按秩合并，默认合并到f(较小值)上
        if (rootF != rootT) {
            int rF = r[rootF];
            int rT = r[rootT];
            parents[rootT] = rootF;
            // 因为不会存在重复的区间合并（外层用map去重了），直接加就行，不会出现重复区间反复加
            r[rootF] = rF + rT;
        }
    }

    private void union2(int f, int t, int[] parents, int[] rank, int[] r) {
        int rootF = find(f, parents);
        int rootT = find(t, parents);
        // 按秩合并
        if (rootF == rootT) {
            return;
        }
        // 按秩合并，根节点可能挂在连续序列的中间节点上，不影响结果
        int rF = r[rootF];
        int rT = r[rootT];
        if (rank[rootF] < rank[rootT]) {
            parents[rootF] = rootT;
            r[rootT] = rF + rT;
        } else if (rank[rootF] > rank[rootT]) {
            parents[rootT] = rootF;
            r[rootF] = rF + rT;
        } else {
            parents[rootT] = rootF;
            r[rootF] = rF + rT;
            rank[rootF]++;
        }
    }

    private int find(int i, int[] parents) {
        if (i != parents[i]) {
            parents[i] = find(parents[i], parents);
        }
        return parents[i];
    }

}
