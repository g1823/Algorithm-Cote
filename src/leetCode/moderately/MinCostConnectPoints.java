package leetCode.moderately;

/**
 * @author: gj
 * @description: 1584. 连接所有点的最小费用
 */
public class MinCostConnectPoints {

    /**
     * Prim解法
     */
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        if (n <= 1) {
            return 0;
        }
        int ans = 0;
        boolean[] S = new boolean[n];
        int[] dist = new int[n];
        S[0] = true;
        for (int i = 1; i < n; i++) {
            dist[i] = Math.abs(points[i][0] - points[0][0]) + Math.abs(points[i][1] - points[0][1]);
        }
        for (int i = 0; i < n-1; i++) {
            int min = getMin(dist, S);
            S[min] = true;
            ans += dist[min];
            update(dist, S, points, min);
        }
        return ans;
    }

    private int getMin(int[] dist, boolean[] s) {
        int t = Integer.MAX_VALUE, r = -1;
        for (int i = 0; i < dist.length; i++) {
            if (!s[i]) {
                if (t > dist[i]) {
                    t = dist[i];
                    r = i;
                }
            }
        }
        return r;
    }

    private void update(int[] dist, boolean[] s, int[][] points, int p) {
        int x = points[p][0], y = points[p][1];
        for (int i = 0; i < dist.length; i++) {
            if (!s[i]) {
                dist[i] = Math.min(Math.abs(points[i][0] - x) + Math.abs(points[i][1] - y), dist[i]);
            }
        }
    }
}
