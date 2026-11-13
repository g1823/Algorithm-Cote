package review;

import java.util.PriorityQueue;

/**
 * @author: gj
 * @description: 295. 数据流的中位数 -复习
 *
 */
public class MedianFinder_295 {
    class MedianFinder {

        PriorityQueue<Integer> min;
        PriorityQueue<Integer> max;

        public MedianFinder() {
            min = new PriorityQueue<>();
            max = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        }

        public void addNum(int num) {
            // 插入元素
            if (max.isEmpty() || max.peek() > num) {
                max.offer(num);
            } else {
                min.offer(num);
            }
            // 调整两个堆的元素数量
            if (max.size() > min.size() + 1) {
                int t = max.poll();
                min.offer(t);
            } else if (min.size() > max.size()) {
                int t = min.poll();
                max.offer(t);
            }
        }

        public double findMedian() {
            if (max.size() == min.size()) {
                return max.peek() / 2.0 + min.peek() / 2.0;
            }
            return max.peek();
        }
    }
}
