package com.example.reducer;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Stage 1
 * - 规则：连续 >=3 的相同字符，整段删除；直到稳定。
 * - 思路：用“运行长度栈（字符 + 次数）”单趟扫描，遇到 >=3 立刻弹掉；
 *         弹掉后如果两段字符相接、需要合并并继续检查，直到稳定。
 * - 复杂度：O(n) 时间，O(n) 空间（最坏）。
 */
public class Stage1Reducer implements Reducer {

    /** 局部的小数据结构，避免与 Stage2 产生耦合。 */
    private static final class Run {
        final char ch;
        int len;
        Run(char ch, int len) {
            this.ch = ch;
            this.len = len;
        }
    }

    @Override
    public String reduce(String s) {
        if (s == null || s.isEmpty()) return "";

        Deque<Run> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // 正常积累 run
            if (!stack.isEmpty() && stack.peek().ch == c) {
                stack.peek().len++;
            } else {
                stack.push(new Run(c, 1));
            }

            // 一旦顶端 run 达到阈值，立刻弹出并做“级联合并”
            while (!stack.isEmpty() && stack.peek().len >= 3) {
                stack.pop(); // 整段删除

                // 删除后相邻 run 可能相接（例如 x...|aaa|...x），需要合并并继续检查
                mergeTopTwoIfSame(stack);

                // 合并后有可能再形成 >=3，继续 while 检查
            }
        }

        // 自底向上输出
        StringBuilder out = new StringBuilder();
        for (var it = stack.descendingIterator(); it.hasNext(); ) {
            Run r = it.next();
            out.append(String.valueOf(r.ch).repeat(r.len));
        }
        return out.toString();
    }

    /** 若栈顶两个 run 的字符相同，则把它们并成一个；用于消除后的连锁合并。 */
    private static void mergeTopTwoIfSame(Deque<Run> stack) {
        boolean merged = true;
        while (merged && stack.size() >= 2) {
            Run top = stack.pop();
            Run next = stack.pop();
            if (top.ch == next.ch) {
                next.len += top.len;
                stack.push(next);
            } else {
                // 复原顺序
                stack.push(next);
                stack.push(top);
                merged = false;
            }
        }
    }
}