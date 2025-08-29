package com.vengat.algsandjava.algs;

public class JumpWays {

    static Long jump_ways(Integer n) {
        // Write your code here.
        if (0 <= n && n <= 2)
            return Long.valueOf(n);
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i < (n + 1); i++) {
            if (i % 2 == 0)
                dp[i] = dp[i - 1] + dp[i - 2];
            else {
                dp[i] = dp[i - 1] + dp[i - 2] + 1;
            }
        }
        return Long.valueOf(dp[n]);
    }

}
