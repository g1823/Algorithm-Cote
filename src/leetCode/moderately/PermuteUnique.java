package leetCode.moderately;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author: gj
 * @description: 47.全排列 Ⅱ （重复元素）
 */
public class PermuteUnique {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        dfs(nums, new boolean[nums.length], res, new ArrayList<Integer>());
        return res;
    }

    /**
     * 跟组合（40-不重复，90-重复）类似
     * 对比46，主要需要解决重复的问题。
     * 本质上就是“同一层不能选相同值，同一树枝可以选相同值”：
     * - 就是每一层一定会选一个元素，在同一层不能选出相同元素，否则到下一层就会有重复前缀了，导致结果重复。
     * 解决：
     * 1. 最简单，直接set记录本层已经取过的元素。
     * 2. 参考90，通过和上一个元素对比来判断，详细解释在代码注释中。
     *
     * 补充说明：
     * - 方案1（每层开一个 HashSet 记录本层取过的值）时间上多了一层哈希开销，空间每层 O(不重复值个数)；
     *   方案2（与上一个元素比较 + used）是同一思路的 O(1) 判断，代码更短，面试常用。
     * - 方案2 成立依赖两个前提：①排序让相同值相邻；②for 从左往右遍历，保证同一层里 i-1 一定先于 i 被处理过。
     */
    private void dfs(int[] nums, boolean[] used, List<List<Integer>> res, ArrayList<Integer> curNodes) {
        if (curNodes.size() == nums.length) {
            res.add(new ArrayList<>(curNodes));
            return;
        }
        // 因为是排列，因此不需要像组黑一样必须向后取
        // 排列没有“往后”的概念——每个位置都可能放任意一个还没用过的下标，所以这里从 0 开始遍历。
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            // i>0:这里目的是限制同一层不取相同元素，0前面没有元素因此无需判断
            // nums[i] == nums[i - 1] && !used[i - 1]：
            // - 根据遍历顺序从左往右，可以知道，走到i时，i-1一定已经被处理了
            // - used[i-1] == true，表示i-1在当前路径上，但是不是本层取的，下面会接好
            // - used[i-1] == false，表示i-1不在当前路径上，要么是本层取过后回溯了，要么就是i-2的时候取过-1被剪枝了
            // 补充（上面两行的准确读法）：
            // - used[i-1] == true：i-1 已经被上一层取走、正躺在当前路径里，此时再取 i 属于同一根“树枝”继续加深，
            //   合法。[1,1,2] 里 [1,1,...] 这条分支就是靠它产出的。
            // - used[i-1] == false：i-1 不在路径上，说明同一“树层”里已经用过这个值（取完回溯后恢复成 false），
            //   再取会产出重复前缀，直接 continue。这就是“同层不能选相同值，同一树枝可以选相同值”。
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }
            used[i] = true;
            curNodes.add(nums[i]);
            dfs(nums, used, res, curNodes);
            used[i] = false;
            curNodes.subList(curNodes.size() - 1, curNodes.size()).clear();
        }
    }
}
