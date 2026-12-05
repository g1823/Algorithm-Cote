package leetCode.moderately;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author: gj
 * @description: 90. 子集 Ⅱ
 */
public class subsetsWithDup {

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        // 排序：让相同元素相邻，才能用 nums[i] == nums[i - 1] 判断同层是否重复
        Arrays.sort(nums);
        dfs(nums, res, 0, new ArrayList<Integer>());
        return res;
    }

    /**
     * 每个节点都对应一个子集，所以进函数先收集，再往下扩展。
     *
     * @param index 本层允许使用的最小下标，保证只会往右取，不会回头取已经跳过的元素
     */
    private void dfs(int[] nums, List<List<Integer>> res, int index, List<Integer> curNodes) {
        // 每个节点都是一个子集，先收集；空集由根调用在这一行收集，不需要外面提前 add
        res.add(new ArrayList<>(curNodes));

        // 从 index 开始枚举本层放下标 i，i = index 就是取元素，不存在"路径不变的下钻"
        for (int i = index; i < nums.length; i++) {
            // 同层去重：i > index 表示不是本层第一个分支，
            // 此时若 nums[i] 与上一个分支的值相同，两条分支会产出完全一样的子集，跳过
            // 注意是 i > index（同一层内），不是 i > 0，否则会把不同层的合法选择也剪掉
            if (i > index && nums[i] == nums[i - 1]) {
                continue;
            }
            curNodes.add(nums[i]);
            // 下一层的起点是 i + 1：同一个下标只能用一次（子集元素不重复使用）
            dfs(nums, res, i + 1, curNodes);
            // 回溯：恢复路径，状态标记（本题没有 used 数组）不需要恢复
            curNodes.remove(curNodes.size() - 1);
        }
    }
}
