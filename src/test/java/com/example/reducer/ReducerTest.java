package com.example.reducer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReducerTest {

    @Test
    void stage1_givenExample1() {
        Reducer r = new Stage1Reducer();
        assertEquals("d", r.reduce("aabcccbbad"));
    }


    @Test
    void stage1_givenExample2() {
        Reducer r = new Stage1Reducer();
        assertEquals("abbad", r.reduce("abcccbad"));
    }

    @Test
    void stage1_edge_noTriples() {
        Reducer r = new Stage1Reducer();
        assertEquals("abc", r.reduce("abc"));
    }

    @Test
    void stage1_chainReaction() {
        Reducer r = new Stage1Reducer();
        assertEquals("", r.reduce("aaabbbccc"));
    }

    @Test
    void stage2_givenExample1() {
        Reducer r = new Stage2Reducer();
        assertEquals("d", r.reduce("aabcccbbad"));
    }

    @Test
    void stage2_givenExample2() {
        Reducer r = new Stage2Reducer();
        assertEquals("d", r.reduce("abcccbad"));
    }

    @Test
    void stage2_chainReaction() {
        Reducer r = new Stage2Reducer();
        // aaa -> (removed), bbb -> a, then may change further
        assertEquals("", r.reduce("aaabbb"));
    }

    @Test
    void stage2_mixed() {
        Reducer r = new Stage2Reducer();
        assertEquals("ab", r.reduce("ab"));
    }


}
