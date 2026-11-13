package review;

import java.util.ArrayList;
import java.util.List;

/**
 * @author: gj
 * @description: 46. 全排列 - 复习
 */
public class Permute_46 {
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(nums, new boolean[nums.length], res, new ArrayList<Integer>());
        return res;
    }

    private static void dfs(int[] nums, boolean[] used, List<List<Integer>> res, List<Integer> curNodes) {
        if (curNodes.size() == nums.length) {
            res.add(new ArrayList<>(curNodes));
            return;
        }
        for (int i = 0; i < used.length; i++) {
            if (!used[i]) {
                curNodes.add(nums[i]);
                used[i] = true;
                dfs(nums, used, res, curNodes);
                curNodes.subList(curNodes.size() - 1, curNodes.size()).clear();
                used[i] = false;
            }
        }
    }


}
