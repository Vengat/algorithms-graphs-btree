package com.vengat.algsandjava.misc_problems;

public interface CheckSumCalculator {

    public int calculateCheckSum();

    // public int calculateCheckSumExtensible(java.util.function.Function<int[],
    // Integer> customLogic);

    public int calculateCheckSumFullyExtensible(java.util.function.Function<int[][], Integer> customLogic);

}
