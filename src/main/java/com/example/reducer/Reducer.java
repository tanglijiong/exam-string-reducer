package com.example.reducer;

public interface Reducer {
    /**
     * Reduce the input string according to the rule until no more changes happen.
     * @param s input consisting of lowercase a-z
     * @return the fully reduced string
     */
    String reduce(String s);

}
