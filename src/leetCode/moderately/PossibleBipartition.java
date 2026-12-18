package leetCode.moderately;

import java.util.ArrayList;
import java.util.List;

/**
 * @author: gj
 * @description: 886. 可能的二分法
 */
public class PossibleBipartition {
    public static void main(String[] args) {
        int[][] dislikes = new int[][]{{1, 2}, {1, 3}, {2, 4}};
        System.out.println(new PossibleBipartition().possibleBipartition(4, dislikes));
    }

    public boolean possibleBipartition(int n, int[][] dislikes) {
        List<List<Integer>> grap = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            grap.add(new ArrayList<>());
        }
        for (int[] dislike : dislikes) {
            // 题目有n个人，从1开始
            grap.get(dislike[0] - 1).add(dislike[1] - 1);
            grap.get(dislike[1] - 1).add(dislike[0] - 1);
        }

        int[] color = new int[n];
        for (int i = 0; i < grap.size(); i++) {
            if (color[i] == 0 && !dfs(i, 1, color, grap)) {
                return false;
            }
        }
        return true;
    }

    private boolean dfs(int i, int c, int[] color, List<List<Integer>> grap) {
        if (color[i] != 0) {
            if (color[i] == c) {
                return true;
            } else {
                return false;
            }
        }
        color[i] = c;
        c = c == 1 ? 2 : 1;
        for (Integer j : grap.get(i)) {
            if (!dfs(j, c, color, grap)) {
                return false;
            }
        }
        return true;
    }

}
