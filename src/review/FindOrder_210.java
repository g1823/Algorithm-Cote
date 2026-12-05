package review;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * @author: gj
 * @description: 210. 课程表 II_复习
 */
public class FindOrder_210 {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // 不需要学习时或者最多只有一个前置课程时可以直接返回true
        if (numCourses == 0) {
            return new int[0];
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
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            if (!dfs(nodes, visited, i, res)) {
                return new int[0];
            }
        }
        if (res.size() < numCourses) {
            return new int[0];
        }
        int[] r = new int[numCourses];
        for (int i = 0; i < r.length; i++) {
            r[i] = res.get(i);
        }
        return r;
    }

    private boolean dfs(List<List<Integer>> nodes, int[] visited, int i, List<Integer> res) {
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
            if (!(dfs(nodes, visited, integer, res))) {
                return false;
            }
        }
        visited[i] = 2;
        res.add(i);
        return true;
    }

    /**
     * bsf
     */
    public int[] findOrder2(int numCourses, int[][] prerequisites) {
        // 不需要学习时或者最多只有一个前置课程时可以直接返回true
        if (numCourses == 0) {
            return new int[0];
        }
        // 先构建邻接表(下标表示目标课程，值表示需要学i目标课程后才可以学的其他课程)
        List<List<Integer>> nodes = new ArrayList<>(numCourses);
        // indeg[i]表示课程i的入度，也就是需要先修几门课程后才可以修当前课程
        int[] indeg = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            nodes.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            nodes.get(prerequisite[1]).add(prerequisite[0]);
            indeg[prerequisite[0]]++;
        }
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indeg[i] == 0) {
                queue.add(i);
            }
        }
        int[] r = new int[numCourses];
        int idx = 0;
        // 出现环的话，对应入度永远不可能为0，也就不会加入队列，提前结束后idx的数量会小于节点数量
        while (!queue.isEmpty()) {
            Integer poll = queue.poll();
            r[idx++] = poll;
            for (Integer i : nodes.get(poll)) {
                indeg[i]--;
                if (indeg[i] == 0) {
                    queue.add(i);
                }
            }
        }
        if (idx < numCourses) {
            return new int[0];
        }
        return r;
    }

}
