package com.example.reducer;

public class Main {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java -jar app.jar <stage1|stage2> <lowercase-string>");
            return;
        }
        String mode = args[0];
        String input = args[1];
//        String mode = "stage2";
//        String input = "aabbb";
        // 策略模式-分派策略
        Reducer reducer = "stage2".equalsIgnoreCase(mode) ? new Stage2Reducer() : new Stage1Reducer();
        System.out.println(reducer.reduce(input));
    }
}
