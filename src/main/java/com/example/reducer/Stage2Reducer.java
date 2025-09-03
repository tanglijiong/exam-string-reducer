package com.example.reducer;

/**
 * Stage 2
 * - 规则：连续 >=3 的相同字符，替换为“它的前一个字母”；如果是 'a' 则删除。
 * - 约定：当一轮中存在多段满足条件时，**优先处理最右侧的那一段**（rightmost priority）。
 * - 实现：每一轮扫描，找到最右侧 run(>=3) 并替换/删除；循环直到没有可处理的 run。
 * - 复杂度：最坏 O(k * n)，k 为触发次数
 */
public class Stage2Reducer implements Reducer {

    @Override
    public String reduce(String s) {
        if (s == null || s.isEmpty()) return "";

        StringBuilder sb = new StringBuilder(s);

        while (true) {
            int n = sb.length();

            // 1) 找最右侧满足 >=3 的 run
            int start = -1, end = -1;   // [start, end)
            char runChar = 0;

            for (int i = 0; i < n; ) {
                int j = i + 1;
                char ch = sb.charAt(i);
                while (j < n && sb.charAt(j) == ch) j++;
                if (j - i >= 3) {       // 记录为“当前最右”
                    start = i;
                    end = j;
                    runChar = ch;
                }
                i = j;
            }

            if (start == -1) {
                // 没有任何 >=3 的 run，稳定
                break;
            }

            // 2) 替换 / 删除
            char repl = previousOrZero(runChar);
            if (repl == 0) {
                sb.delete(start, end);                  // 'aaa' 这类无前驱 -> 删除
            } else {
                sb.replace(start, end, String.valueOf(repl)); // 'bbb'->'a', 'ccc'->'b'...
            }
            // 3) 继续下一轮；由于我们每次只做最右一段，行为是确定且与单测一致的
        }

        return sb.toString();
    }

    /** 'b'->'a', 'c'->'b', ..., 'a' 没有前驱用 0 表示删除。 */
    private static char previousOrZero(char c) {
        return (c > 'a') ? (char) (c - 1) : 0;
    }
}