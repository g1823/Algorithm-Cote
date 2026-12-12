package leetCode.simple;

/**
 * @author: gj
 * @description: 459. 重复的子字符串
 */
public class RepeatedSubstringPattern {
    /**
     * 使用KMP的next数组快速计算
     */
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        int[] next = new int[n + 1];
        initNext(s, next);
        /**
         * 使用 KMP 的 next 数组，O(n) 判定。
         *
         * 记号：n = s.length()；k = next[n] 表示整个串的最长相等真前后缀长度；令 d = n - k。
         *
         * 命题：s 能由某个子串重复至少两次构成  ⟺  next[n] > 0 且 n % (n - next[n]) == 0。
         *
         * ── 证明 1：相等真前后缀 与 周期 是同一件事 ──
         * 已知 next[n] = k 表示 S[0, k-1] = S[n-k, n-1]。
         * 令 p = n - k。对任意 0 ≤ i < n - p（即 0 ≤ i < k，此时 i + p ≤ n - 1），
         *   S[i] 落在前缀 S[0, k-1] 里，S[i+p] 落在后缀 S[n-k, n-1] 里，
         *   二者是「前后缀相等」中的对应位置，故 S[i] = S[i+p]，即 p 是 s 的一个周期。
         * 反过来，若 p 是周期（对 0 ≤ i < n - p 有 S[i] = S[i+p]），取 k = n - p，
         *   则对 0 ≤ i < k 有 S[i] = S[i+p] = S[i+n-k]，
         *   即 S[0, k-1] = S[n-k, n-1]，k 是一个相等真前后缀长度。∎
         * （原稿写成「0 ≤ i ≤ n-p = k」，会让 i+p 取到 n 越界一位，正确是 0 ≤ i < n-p。）
         *
         * ── 证明 2：d = n - next[n] 是最小周期 ──
         * 任取一个周期 p，由证明 1 的逆命题，n - p 是相等真前后缀长度；
         * next[n] 是最大的相等真前后缀长度，故 n - p ≤ next[n]，即 p ≥ n - next[n] = d。
         * 而 d 本身也是周期（证明 1 正向），所以 d 就是最小周期。∎
         * （原稿这里的 next[n-1] 应为 next[n]：next[j] 对应前 j 个字符，整串是 next[n]。）
         *
         * ── 证明 3：充分性与必要性 ──
         * (⇐ 充分) 若 next[n] > 0 且 d | n：由证明 1 知 d 是周期，即 S[i] = S[i+d]（0 ≤ i < n-d）。
         *   于是沿下标模 d 的每个等价类内部字符全相同，S[i] = S[i mod d]，
         *   所以 s = U + U + ... + U（共 n/d 份），U = S[0, d-1]，且 n/d ≥ 2。成立。
         * (⇒ 必要) 设 s 由长度 p 的单元重复 r ≥ 2 次构成，即 n = r·p，于是 p ≤ n/2。
         *   p 是周期；由证明 2 得 d ≤ p，故 d + p ≤ 2p ≤ n。
         *   由 Fine-Wilf 引理（两个周期之和不超过串长时，它们的 gcd 也是周期），
         *   gcd(d, p) 也是周期；但 d 已是最小周期，故 gcd(d, p) = d，即 d | p，从而 d | n。∎
         *
         * ── 边界：为什么必须写 next[n] > 0 ──
         * 若 next[n] = 0，则 d = n，n % n == 0 也成立，但「重复 1 次」不算重复构成。
         * 例："a"（n = 1）、"abc"（n = 3，next[3] = 0）都必须返回 false。
         * 例：n = 7 的 "abababa"，next[7] = 5 → d = 2，7 % 2 != 0 → false；
         *     "abacaba"，next[7] = 3 → d = 4，7 % 4 != 0 → false。
         */
        if (next[n] > 0 && n % (n - next[n]) == 0) {
            return true;
        }
        return false;
    }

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
