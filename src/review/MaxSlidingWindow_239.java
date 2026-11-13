package review;

import java.util.Deque;
import java.util.LinkedList;

/**
 * @author: gj
 * @description: 239. 滑动窗口最大值 -复习
 */
public class MaxSlidingWindow_239 {

    /**
     * 使用队列，题目要求的是连续区间内最大值，可以想到：
     * 因为是取最大值，那么区间内一旦加入一个较大的值，那么其前面所有的值都不会是最大的，可以直接舍弃。
     * 举例：队列元素说明(x,y)表示下标y，值为x
     * 队列内元素为：（5，2），（4，3），（3，2）
     * 对于下一个元素 (6,4),下标为4的元素更新，会比2,3,4更难淘汰，前面下标为 2,3,4的元素在区间内永远不可能为最大值，可以直接舍弃了。
     * 然后若下一个元素为(3,4)，虽然值更小，但是依旧需要加入到队列后面，因为其可能是后续区间内较大的值。
     * 最后就是每次新来一个元素，需要更新队列，去除掉超区间范围的，去除掉下标更小，值还小于新元素的
     */
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];
        int j = 0;
        Deque<Integer> deque = new LinkedList<>();
        for (int i = 0; i < nums.length; i++) {
            // 清除下标超出区间范围的
            while (!deque.isEmpty() && deque.peekFirst() <= i - k){
                deque.pollFirst();
            }
            // 从队尾清除下标和值小于当前元素的
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]){
                deque.pollLast();
            }
            // 插入当前元素，更新区间最大值
            deque.addLast(i);
            if(i >= k - 1){
                res[j++] = nums[deque.peekFirst()];
            }
        }
        return res;
    }

    /**
     * 数组模拟双端队列：q 存下标，[head, tail) 为有效区间
     * 相比 LinkedList<Integer> 省掉装箱/解引用，入队出队都是纯数组访问
     * 时间 O(n)（每个下标最多入队一次、出队一次），空间 O(n)（队列数组），额外空间仍是 O(k)
     */
    public int[] maxSlidingWindow2(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        int[] q = new int[n];
        int head = 0, tail = 0;   // q[head] 是队首（当前窗口最大值下标），tail 是队尾后一位
        int resIdx = 0;
        for (int i = 0; i < n; i++) {
            // 队首下标越过窗口左边界 i-k+1，弹出
            while (head < tail && q[head] <= i - k) {
                head++;
            }
            // 队尾值不大于当前值，永远不会再成为最大值，弹出
            while (head < tail && nums[q[tail - 1]] <= nums[i]) {
                tail--;
            }
            q[tail++] = i;
            if (i >= k - 1) {
                res[resIdx++] = nums[q[head]];
            }
        }
        return res;
    }
}
