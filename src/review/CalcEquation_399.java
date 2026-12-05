package review;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: gj
 * @description: 399. 除法求值_复习
 */
public class CalcEquation_399 {

    /**
     * 原始解法dfs，现在并查集
     */
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        // key：表达式变量，value:坐标
        Map<String, Integer> map = new HashMap<>();
        int index = 0;
        for (List<String> equation : equations) {
            String s1 = equation.get(0);
            if (!map.containsKey(s1)) {
                map.put(s1, index++);
            }
            String s2 = equation.get(1);
            if (!map.containsKey(s2)) {
                map.put(s2, index++);
            }
        }
        int n = map.size();
        int[] parents = new int[n];
        int[] rank = new int[n];
        // 存储比值：weights = i/parents[i]
        double[] weights = new double[n];
        Arrays.fill(weights, 1.0);
        for (int i = 0; i < n; i++) {
            parents[i] = i;
        }
        for (int i = 0; i < equations.size(); i++) {
            String s1 = equations.get(i).get(0);
            String s2 = equations.get(i).get(1);
            double v = values[i];
            int f = map.get(s1);
            int t = map.get(s2);
            union(f, t, v, parents, rank, weights);
        }

        // 逐条查询
        double[] ans = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            Integer x = map.get(queries.get(i).get(0));
            Integer y = map.get(queries.get(i).get(1));
            // 未在任何方程中出现过的变量，即使查询 a/a 也无法确定，一律 -1.0
            if (x == null || y == null) {
                ans[i] = -1.0;
                continue;
            }
            int rootX = find(x, parents, weights);
            int rootY = find(y, parents, weights);
            if (rootX != rootY) {
                ans[i] = -1.0;
            } else {
                // 同根：x / y = (x / root) / (y / root)
                ans[i] = weights[x] / weights[y];
            }
        }
        return ans;
    }

    /**
     * 合并 f、t，已知 f / t = v（f、t 为映射后的编号）。
     * 约定：weights[i] = i / parents[i]（节点到父的比值），parents 初始自指，weights 初始全为 1.0。
     * --
     * 核心公式：rootF / rootT = (rootF / f) * (f / t) * (t / rootT)
     *                        = (1 / weights[f]) * v * weights[t]
     *                        = v * weights[t] / weights[f]
     * 只有 v 在分子上——它才是 f 与 t 之间的换算比例；
     * weights[f]、weights[t] 的方向是「节点→父」，与 rootF/rootT 相反，所以 weights[f] 取倒数。
     * --
     * 例 1：a / b = 2，union(a, b, 2)
     *   find(a) = a，weight[a] = 1；find(b) = b，weight[b] = 1
     *   ratio = 2 * 1 / 1 = 2 → parents[a] = b，weights[a] = 2
     *   校验 a / b = weight[a] = 2 ✔
     * --
     * 例 2：此前 a/b = 2、b/c = 3 已把 a 压到 c 下（parents[a] = c，weights[a] = 6），
     *   现在来 a / d = 7，union(a, d, 7)
     *   find(a) = c，weight[a] = 6；find(d) = d，weight[d] = 1
     *   ratio = 7 * 1 / 6 = 7/6 → parents[c] = d，weights[c] = 7/6
     *   校验 a / d = weights[a] * weights[c] = 6 * 7/6 = 7 ✔
     * --
     * 注意：必须先 find 再读 weights，否则读到的是压缩前的旧值。
     */
    private void union(int f, int t, double v, int[] parents, int[] rank, double[] weights) {
        int rootF = find(f, parents, weights);
        int rootT = find(t, parents, weights);
        // 已连通：f/t 的比值由 weights 隐含，题面保证与 v 不矛盾，不用合并
        if (rootF == rootT) {
            return;
        }
        double ratio = v * weights[t] / weights[f];
        if (rank[rootF] < rank[rootT]) {
            // rootF 挂到 rootT 下：weight[rootF] 正是 rootF/rootT
            parents[rootF] = rootT;
            weights[rootF] = ratio;
        } else {
            // rootT 挂到 rootF 下：weight[rootT] 是 rootT/rootF，恰为 ratio 的倒数
            parents[rootT] = rootF;
            weights[rootT] = 1.0 / ratio;
            if (rank[rootF] == rank[rootT]) {
                rank[rootF]++;
            }
        }
    }

    private int find(int i, int[] parents, double[] weights) {
        if (i != parents[i]) {
            int p = parents[i];                        // 先存老父，后面 parents[i] 会被覆盖成根
            parents[i] = find(p, parents, weights);    // 递归压到根，weights[p] 刷新为「p → 根」
            weights[i] = weights[i] * weights[p];      // 「i → 老父」×「老父 → 根」
        }
        return parents[i];
    }
}
