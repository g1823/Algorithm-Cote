package leetCode.moderately;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author: gj
 * @description: 40. 组合总和 Ⅱ
 */
public class combinationSum2 {

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        // 排序：相同元素变成连续区间，既能按值分组，也让"当前值 > 剩余值"的剪枝成立
        Arrays.sort(candidates);
        dfs(candidates, target, res, 0, new ArrayList<Integer>());
        return res;
    }

    /**
     * 按值分组枚举个数：
     * 每层只处理 candidates[index] 这一个值（连同后面所有相等的副本），
     * 决定取 0 / 1 / ... / cnt 个，然后直接跳到"下一个不同的值"继续递归。
     *
     * 为什么这样能去重：组合里的"1"用的是哪一个副本，由"取几个"唯一决定，
     * 不再出现"用第 0 个 1"和"用第 1 个 1"两条不同路径产出同一个组合的情况。
     */
    private static void dfs(int[] candidates, int target, List<List<Integer>> res, int index, List<Integer> curNodes) {
        // 剩余值正好凑满，收集一条解。必须立刻 return，否则会继续往下走、重复收集
        if (target == 0) {
            res.add(new ArrayList<>(curNodes));
            return;
        }
        // 所有值都试过了，仍然没凑满
        if (index >= candidates.length) {
            return;
        }
        int curVal = candidates[index];
        // 剪枝：数组升序，当前值已经大于剩余 target，后面的值只会更大，整条分支无解
        if (curVal > target) {
            return;
        }
        // 找出与 curVal 相等的连续区间 [index, end)，cnt 就是这个值可用几个
        int end = index;
        while (end < candidates.length && candidates[end] == curVal) {
            end++;
        }
        int cnt = end - index;
        // k 表示本轮取几个 curVal，k = 0 等价于"这个值不取"
        int k = 0;
        while (k <= cnt && k * curVal <= target) {
            // 先进递归：此刻路径末尾已经有 k 个 curVal
            dfs(candidates, target - k * curVal, res, end, curNodes);
            // 递归返回后补一个，为下一轮 k + 1 准备
            curNodes.add(curVal);
            k++;
        }
        // 回溯：循环里每轮都 add 了一个，退出时路径末尾多出 k 个，一次性删干净
        // 注意 subList 只是视图，必须再 .clear() 才真的删除
        curNodes.subList(curNodes.size() - k, curNodes.size()).clear();
    }
}
