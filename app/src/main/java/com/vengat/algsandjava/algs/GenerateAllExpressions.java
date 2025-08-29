package com.vengat.algsandjava.algs;

import java.util.ArrayList;

public class GenerateAllExpressions {
     
    static ArrayList<String> generate_all_expressions(String s, Long target) {
        // Write your code here.
        ArrayList<String> expressions = new ArrayList<>();
        generateAll(s, target, 0L, 0L, s, 0, expressions);
        return expressions;
    }
    
    static void generateAll(String s, Long target, Long computedValue, Long lastValue, String expression, int charPos, ArrayList<String> expressions) {
        if (charPos == s.length()) {
            if (target.equals(computedValue)) {
                expressions.add(expression);
            }
        } else {
            for (int i = charPos + 1; i <= s.length(); i++) {
                String left = s.substring(charPos, i);
                Long leftVal = Long.parseLong(left);
    
                if (left.startsWith("0") && left.length() > 1) continue;
    
                if (charPos == 0) {
                    generateAll(s, target, leftVal, leftVal, left, i, expressions);
                } else {
                    // join
                    generateAll(s, target, computedValue * 10 + leftVal - lastValue, lastValue * 10 + leftVal, expression + left, i, expressions);
                    // multiplication
                    generateAll(s, target, computedValue - lastValue + lastValue * leftVal, lastValue * leftVal, expression + "*" + left, i, expressions);
                    // addition
                    generateAll(s, target, computedValue + leftVal, leftVal, expression + "+" + left, i, expressions);
                }
            }
        }
    }
}
