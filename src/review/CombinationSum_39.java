package review;

import java.util.ArrayList;
import java.util.List;

/**
 * @author: gj
 * @description: 39. 组合总和 -复习
 */
public class CombinationSum_39 {
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        // 可以使用完全背包的方式求组合，但是需要dp数组不再记录数量，需要记录每个数量的明细
        // 即原来dp[i]=5表示前k个元素组合出i有5种方案，但是题目要求返回明细而不是数量，就得记录这个5代表具体元素组合了。
        // 所以不如直接使用dfs递归处理，利用栈空间存储回溯元素即可。
        List<List<Integer>> res = new ArrayList<>();
        dfs(res, candidates, 0, new ArrayList<Integer>(), target);
        return res;
    }

    private static void dfs(List<List<Integer>> res, int[] candidates, int index, List<Integer> curNodes, int target) {
        // 先判 target == 0，再判下标到头：否则最后一个元素刚好凑满的那层会被 index == length 提前拦掉，漏解
        if (target == 0) {
            res.add(new ArrayList<>(curNodes));
            return;
        }
        if (index == candidates.length) {
            return;
        }
        int val = candidates[index];
        // 本轮放 cnt 个 val：先递归（此时路径里是 cnt 个），返回后再往末尾补一个，进入 cnt+1
        int cnt = 0;
        while (cnt * val <= target) {
            dfs(res, candidates, index + 1, curNodes, target - cnt * val);
            curNodes.add(val);
            cnt++;
        }
        // 回溯：本轮往路径末尾加了 cnt 个 val，全部删掉
        // subList 只是视图，必须再 .clear() 才真的删除
        curNodes.subList(curNodes.size() - cnt, curNodes.size()).clear();
    }
}

