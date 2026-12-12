package review;

/**
 * @author: gj
 * @description: 28. 找出字符串中第一个匹配项的下标_复习
 */
public class StrStr_28 {

    public int strStr(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        int[] next = new int[m + 1];
        initNext(needle, next);
        for (int i = 0, j = 0; i < n; ) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == m) {
                    // 整个模式串匹配完，起点 = i - m（此时 j 已自增到 m）
                    return i - j;
                }
            } else if (j == 0) {
                // 边界：模式串第 0 个字符就失配，j 已退无可退（next[0] 恒为 0），
                // 只能让主串指针前进一格换起点；若此处也走 j = next[j]，
                // j 和 i 都不会动，会死循环。
                i++;
            } else {
                // 失配：P[0, j-1] 已经匹配成功，直接把模式串滑到它自己的最长相等真前后缀处，
                // 即 j = next[j]，主串指针 i 不回退，这是 KMP 相对暴力的核心优化。
                j = next[j];
            }
        }
        return -1;
    }

    /**
     * 预处理 next 数组。定义：next[j] = 子串 p[0, j-1] 的最长相等真前后缀长度。
     * 因此 next[1] 对应「1 个字符」的前缀，没有真前后缀，恒为 0（数组默认值即可）。
     */
    private void initNext(String p, int[] next) {
        int m = p.length(), j = 0;
        for (int i = 1; i < m; i++) {
            // 先找到前缀的最大相等前缀：失配就沿 next 链往前退，直到能接上或退到 0
            while (j > 0 && p.charAt(i) != p.charAt(j)) {
                j = next[j];
            }
            // 判断当前元素是否相等
            if (p.charAt(i) == p.charAt(j)) {
                j++;
            }
            // next[i + 1] 对应前缀 p[0, i]（共 i+1 个字符）的最大相等真前后缀长度，
            // 上一步若 p[i] 续上了 p[j]，长度就是 j+1，故此处直接写 j
            next[i + 1] = j;
        }
    }
}
