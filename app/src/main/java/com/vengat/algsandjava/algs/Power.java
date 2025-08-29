package com.vengat.algsandjava.algs;

public class Power {
    public int pow(int a, int b) {
        if (a == 0)
            return 0;
        if (b == 0)
            return 1;

        // use bitwise operation
        int result = 1;
        while (b > 0) {
            if ((b & 1) == 1) {
                result *= a;
            }
            a *= a;
            b >>= 1;
        }
        return result;
    }

}
