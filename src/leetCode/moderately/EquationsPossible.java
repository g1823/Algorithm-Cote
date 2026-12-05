package leetCode.moderately;

import java.util.Arrays;

/**
 * @author: gj
 * @description: 990. 等式方程的可满足性
 */
public class EquationsPossible {

    public boolean equationsPossible(String[] equations) {
        int[] parents = new int[26];
        for (int i = 0; i < parents.length; i++) {
            parents[i] = i;
        }
        // 需要先排序，算法的正确性建立在先把所有连通的点连通，然后看不连通的点是否之前已经连通了
        Arrays.sort(equations, (s1, s2) -> {
            char c1 = s1.charAt(1);
            char c2 = s2.charAt(1);
            if (c1 == c2) {
                return 0;
            }
            return c1 == '=' ? -1 : 1;
        });
        int[] rank = new int[26];
        for (String equation : equations) {
            int from = equation.charAt(0) - 'a';
            int to = equation.charAt(3) - 'a';
            boolean isCon = '=' == equation.charAt(1);
            if (isCon) {
                union(from, to, parents, rank);
            } else {
                int rootF = find(from, parents);
                int rootT = find(to, parents);
                if (rootF == rootT) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * 相对 equationsPossible 的优化点：
     * 1. 不对入参排序，不修改调用方传入的数组；
     * 2. 用两趟遍历替代排序，把「先合并全部等式、再校验不等式」的阶段边界显式写在循环里，
     *    不再依赖比较器把 '=' 排在 '!' 之前（原版正确性隐含在排序规则中）；
     * 3. 复杂度由 O(n·log n·α(n)) 降为 O(n·α(n))，两趟共 2n 次 find，额外空间不变。
     */
    public boolean equationsPossible2(String[] equations) {
        int[] parents = new int[26];
        for (int i = 0; i < parents.length; i++) {
            parents[i] = i;
        }
        int[] rank = new int[26];
        // 第一趟：只处理等式，并查集内部的合并顺序不影响最终划分
        for (String equation : equations) {
            if (equation.charAt(1) == '=') {
                union(equation.charAt(0) - 'a', equation.charAt(3) - 'a', parents, rank);
            }
        }
        // 第二趟：连通关系已是最终态，逐条校验不等式
        for (String equation : equations) {
            if (equation.charAt(1) == '!') {
                int rootF = find(equation.charAt(0) - 'a', parents);
                int rootT = find(equation.charAt(3) - 'a', parents);
                if (rootF == rootT) {
                    return false;
                }
            }
        }
        return true;
    }

    private int find(int c, int[] parents) {
        if (c != parents[c]) {
            parents[c] = find(parents[c], parents);
        }
        return parents[c];
    }

    private void union(int from, int to, int[] parents, int[] rank) {
        int rootF = find(from, parents);
        int rootT = find(to, parents);
        if (rank[rootF] > rank[rootT]) {
            parents[rootT] = rootF;
        } else if (rank[rootF] < rank[rootT]) {
            parents[rootF] = rootT;
        } else {
            parents[rootF] = rootT;
            rank[rootT]++;
        }
    }
}
