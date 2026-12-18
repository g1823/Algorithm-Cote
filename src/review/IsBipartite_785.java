package review;

/**
 * @author: gj
 * @description: 785. 判断二分图_复习
 */
public class IsBipartite_785 {

    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];
        for (int i = 0; i < graph.length; i++) {
            // 未染色且以当前节点为初始节点染色失败直接返回
            if (color[i] == 0 && !dfs(i, 1, graph, color)) {
                return false;
            }
        }
        return true;
    }

    private boolean dfs(int i, int c, int[][] graph, int[] color) {
        // 已染色且颜色对不上，直接返回
        if (color[i] != 0) {
            if (color[i] == c) {
                return true;
            } else {
                return false;
            }
        }

        color[i] = c;
        int newC = c == 1 ? 2 : 1;

        for (int j : graph[i]) {
            if (!dfs(j, newC, graph, color)) {
                return false;
            }
        }
        return true;
    }

}
