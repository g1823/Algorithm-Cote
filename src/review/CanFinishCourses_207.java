package review;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author: gj
 * @description: 207. 课程表-复习
 */
public class CanFinishCourses_207 {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // 不需要学习时或者最多只有一个前置课程时可以直接返回true
        if (numCourses == 0 || prerequisites.length <= 1) {
            return true;
        }
        // 先构建邻接表(下标表示目标课程，值表示需要先学习课程)
        List<List<Integer>> nodes = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            nodes.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            nodes.get(prerequisite[0]).add(prerequisite[1]);
        }
        // 0:未访问；1:访问中；2:前置课程可全部学习完，也就是当前节点可学习
        int[] visited = new int[numCourses];
        // 遍历每个节点
        for (int i = 0; i < nodes.size(); i++) {
            if (!dfs(nodes, visited, i)) {
                return false;
            }
        }
        return true;
    }

    private boolean dfs(List<List<Integer>> nodes, int[] visited, int i) {
        // 出现环
        if (visited[i] == 1) {
            return false;
        }
        // 其他路径已经确认该课程可以学完，直接剪枝结束
        if (visited[i] == 2) {
            return true;
        }
        visited[i] = 1;
        for (Integer integer : nodes.get(i)) {
            if(!(dfs(nodes, visited, integer))){
                return false;
            }
        }
        visited[i] = 2;
        return true;
    }

}
